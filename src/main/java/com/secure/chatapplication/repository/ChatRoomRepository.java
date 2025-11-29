package com.secure.chatapplication.repository;



import com.secure.chatapplication.entity.ChatroomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface ChatRoomRepository extends JpaRepository<ChatroomEntity, Long>
{
    Optional<ChatroomEntity> findByUser1IdAndUser2Id(Long u1, Long u2);
    List<ChatroomEntity> findByUser1IdOrUser2Id(Long id1, Long id2);
    Optional<ChatroomEntity> findByUser1Id(Long u1);
}

