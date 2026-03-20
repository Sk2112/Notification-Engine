package com.NotifyEngine.NotifyEngine.Service;

import com.NotifyEngine.NotifyEngine.Dto.RequestDto;
import com.NotifyEngine.NotifyEngine.Entity.NotificationEntity;
import com.NotifyEngine.NotifyEngine.Repository.NotifyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@EnableAsync
public class NotifyService {

    @Autowired
    private NotifyRepository notifyRepository;

    @Autowired
    private  ProcessNotificationAsync processNotificationAsync;

    public NotificationEntity processNotification(RequestDto requestDto){

        NotificationEntity notificationEntity = new NotificationEntity();
      String EmailDto= requestDto.getEmail();
      String messageDto= requestDto.getMessage();

        if(EmailDto == null ||  EmailDto.trim().isEmpty()){
            throw  new RuntimeException(" Received Email is Empty or Invalid");
        }
        if(messageDto == null || messageDto.trim().isEmpty()){
            throw  new RuntimeException(" Received Email is Empty or Invalid");
        }

        notificationEntity.setEmail(requestDto.getEmail());
        notificationEntity.setMessage(requestDto.getMessage());
        notificationEntity.setEventType(requestDto.getEventType());

        notificationEntity.setStatus("PENDING");
        notificationEntity.setCreatedAt(LocalDateTime.now());
        notificationEntity.setSentAt(LocalDateTime.now());
        notificationEntity= notifyRepository.save(notificationEntity);
        // async method is calling
        processNotificationAsync.asyncNotification(notificationEntity.getId());
        return notificationEntity;
    }



    public List<NotificationEntity> notificationEntityList(){
        return notifyRepository.findAll();
    }



    public NotificationEntity notificationEntityById(Long id){
        Optional<NotificationEntity> dbEntity= notifyRepository.findById(id);
        if(dbEntity.isPresent()){
            return dbEntity.get();
        }else{
            throw  new RuntimeException("Entity Not Found at id "+id);
        }
    }
}
