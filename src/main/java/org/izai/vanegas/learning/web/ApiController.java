package org.izai.vanegas.learning.web;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;  
import org.izai.vanegas.learning.services.VideoService;

import org.izai.vanegas.learning.model.VideoEntity;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
@RestController
@RequestMapping("/api")
public class ApiController {

    private final VideoService videoService;

    public ApiController(VideoService videoService) {
        this.videoService = videoService;
    }


    @GetMapping("/videos")
    public ResponseEntity<List<VideoEntity>> getVideos(){
        return ResponseEntity.ok(videoService.getVideos());
    }





}
