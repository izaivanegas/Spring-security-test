package org.izai.vanegas.learning.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.izai.vanegas.learning.model.VideoEntity;
import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<VideoEntity, Long> {

    List<VideoEntity> findByName(String name);

        List<VideoEntity> findByNameContainsIgnoreCase(String name);
    
        List<VideoEntity> findByDescriptionContainsIgnoreCase(String description);
    
        List<VideoEntity> findByNameContainsOrDescriptionContainsAllIgnoreCase(String name, String description);

        @PreAuthorize("#entity.username == authentication.name or hasRole('ROLE_ADMIN')")
    @Override
    void delete(VideoEntity videoEntity);

}
