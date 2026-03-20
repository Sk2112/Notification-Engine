package com.NotifyEngine.NotifyEngine.Controller;

import com.NotifyEngine.NotifyEngine.Dto.RequestDto;
import com.NotifyEngine.NotifyEngine.Dto.ResponseDto;
import com.NotifyEngine.NotifyEngine.Entity.NotificationEntity;
import com.NotifyEngine.NotifyEngine.Service.NotifyService;
import org.hibernate.collection.spi.PersistentBag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class NotifyController {

    @Autowired
    private NotifyService notifyService;


    @PostMapping("/newNotify")
    public ResponseEntity<ResponseDto>  createNotification(@RequestBody RequestDto requestDto){
          NotificationEntity processedNotification=  notifyService.processNotification(requestDto);
          ResponseDto responseDto= new ResponseDto();

          responseDto.setMessage(processedNotification.getMessage());
           String processedStatus= processedNotification.getStatus();

           if(processedStatus.equals("SUCCESS")){
               responseDto.setMessage("Notification Sent Successfully");
               responseDto.setStatus(processedStatus);
           }else if(processedStatus.equals("PENDING")){
               responseDto.setMessage("Notification Sending in Progress");
               responseDto.setStatus(processedStatus);
           }else{
               responseDto.setStatus(processedStatus);
               responseDto.setMessage("Failed to sent Notification");
        }
          return ResponseEntity.ok(responseDto);
    }



        @GetMapping("/history")
    public ResponseEntity<List<ResponseDto>> notificationHistory(){
      List<NotificationEntity> NotificationList= notifyService.notificationEntityList();


      List<ResponseDto> dtoList= new ArrayList<>();

      for(NotificationEntity entity : NotificationList){
          System.out.println(entity.toString());
          ResponseDto dto = new ResponseDto();
          dto.setStatus(entity.getStatus());
           dto.setMessage(entity.getMessage());
           dto.setNotificationId(entity.getId());
           dtoList.add(dto);
      }

      return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/history/{id}")
    public ResponseEntity<ResponseDto>  notificationEntityByid(@PathVariable Long id){
       NotificationEntity entity =  notifyService.notificationEntityById(id);

        ResponseDto dto = new ResponseDto();
          dto.setNotificationId(entity.getId());
          dto.setMessage(entity.getMessage());
          dto.setStatus(entity.getStatus());
       return  ResponseEntity.ok(dto);
    }
}
