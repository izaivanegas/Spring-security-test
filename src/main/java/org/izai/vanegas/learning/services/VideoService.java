package org.izai.vanegas.learning.services;

import java.util.ArrayList;
import java.util.List;

import org.izai.vanegas.learning.model.NewVideo;
import org.izai.vanegas.learning.model.VideoEntity;
import org.izai.vanegas.learning.model.VideoSearch;
import org.izai.vanegas.learning.repository.VideoRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class VideoService {

    private final VideoRepository  videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    List<NewVideo> videos = List.of(new NewVideo("Spring Boot 3.0",""), new NewVideo("Spring Boot 3.1",""), new NewVideo("Spring Boot 3.2","")); 

    public List<VideoEntity> getVideos(){
        return videoRepository.findAll();
    }

    public VideoEntity create(NewVideo newVideo, String username){
        return videoRepository.saveAndFlush(new VideoEntity(username, newVideo.name(), newVideo.description()));        
    }

    public List<VideoEntity> search(VideoSearch videoSearch){
        if(StringUtils.hasText(videoSearch.name()) && StringUtils.hasText(videoSearch.description())){
            return videoRepository.findByNameContainsOrDescriptionContainsAllIgnoreCase(videoSearch.name(), videoSearch.description());
        }
        if(StringUtils.hasText(videoSearch.name())){
            return videoRepository.findByNameContainsIgnoreCase(videoSearch.name());
        }
        if(StringUtils.hasText(videoSearch.description())){
            return videoRepository.findByDescriptionContainsIgnoreCase(videoSearch.description());
        }
        
        return new ArrayList<>();
    }

    
    public void delete(Long videoId){
        videoRepository.findById(videoId).map(videoEntity ->{
            videoRepository.delete(videoEntity);
            return true;
        }).orElseThrow(() -> new RuntimeException("Video no encontrado"));
        
    }
}
