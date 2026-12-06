package com.labnexus.service;

import com.labnexus.dto.NotificationDtos;
import com.labnexus.entity.Notification;
import com.labnexus.entity.UserAccount;
import com.labnexus.repository.NotificationRepository;
import com.labnexus.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationService {
    private final NotificationRepository repo;
    private final UserRepository userRepo;

    public NotificationService(NotificationRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    @Transactional
    public NotificationDtos.NotificationResponse create(NotificationDtos.CreateNotificationRequest req) {
        Notification n = new Notification();
        n.setTitle(req.title());
        n.setMessage(req.message());
        if (req.userId() != null) {
            UserAccount u = userRepo.findById(req.userId()).orElseThrow();
            n.setUser(u);
        }
        Notification saved = repo.save(n);
        return new NotificationDtos.NotificationResponse(saved.getId(), saved.getTitle(), saved.getMessage(), saved.isReadFlag());
    }

    public List<NotificationDtos.NotificationResponse> listByUser(Long userId) {
        return repo.findByUserId(userId).stream()
                .map(n -> new NotificationDtos.NotificationResponse(n.getId(), n.getTitle(), n.getMessage(), n.isReadFlag()))
                .toList();
    }
}
