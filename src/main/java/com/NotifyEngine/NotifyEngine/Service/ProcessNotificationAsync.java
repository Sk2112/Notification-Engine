package com.NotifyEngine.NotifyEngine.Service;


import com.NotifyEngine.NotifyEngine.Dto.RequestDto;
import com.NotifyEngine.NotifyEngine.Dto.ResponseDto;
import com.NotifyEngine.NotifyEngine.Entity.NotificationEntity;
import com.NotifyEngine.NotifyEngine.Repository.NotifyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.sound.midi.Soundbank;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ProcessNotificationAsync {

    @Autowired
    private NotifyRepository notifyRepository;

     @Async
    public void asyncNotification(Long notificationId){

         NotificationEntity existedEntity;
         Optional<NotificationEntity> savedEntity  = notifyRepository.findById(notificationId);
                if(savedEntity.isPresent()){
                    existedEntity = savedEntity.get();}
                else{
                    throw  new RuntimeException("Notification With id : "+notificationId+" not Found");
                }

                int retryCount=0;
               int maxRetry=3;


           while(retryCount < maxRetry){
            try
            { System.out.println("Sending mail at async method at "+ existedEntity.getMessage());

                if(retryCount<2){
                    System.out.println();
                    System.out.println();
                    throw  new RuntimeException("Simulated Failure....");
                }

                existedEntity.setStatus("SUCCESS");
                existedEntity.setSentAt(LocalDateTime.now());
                existedEntity.setRetryCount(retryCount);
                notifyRepository.save(existedEntity);
                break;

            }catch (Exception e)
            {
                retryCount++; // 1->2,
                existedEntity.setRetryCount(retryCount); //2
                if(retryCount==maxRetry){
                   existedEntity.setStatus("FAILED");
                notifyRepository.save(existedEntity);
                    System.out.println("All retries failed");
                }

                try{
                    System.out.println("Waiting for another call..");
                Thread.sleep(5000);
                }catch (Exception exception){
                    System.out.println("Exception Occured...");
                }
            }
        }
    }

}

