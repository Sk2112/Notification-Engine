package com.NotifyEngine.NotifyEngine.Repository;

import com.NotifyEngine.NotifyEngine.Entity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotifyRepository extends JpaRepository<NotificationEntity,Long> {


}
