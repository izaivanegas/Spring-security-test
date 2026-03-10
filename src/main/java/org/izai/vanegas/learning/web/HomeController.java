package org.izai.vanegas.learning.web;

import lombok.extern.slf4j.Slf4j;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.izai.vanegas.learning.model.NewVideo;
import org.izai.vanegas.learning.model.VideoEntity;
import org.izai.vanegas.learning.model.VideoSearch;
import org.springframework.ui.Model;
import org.izai.vanegas.learning.services.VideoService;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;


@Slf4j
@Controller
public class HomeController {

    private final VideoService videoService;

    public HomeController(VideoService videoService) {
        this.videoService = videoService;
    }   


    @GetMapping("/")
    public String home(Model model, Authentication authentication){
        model.addAttribute("authentication", authentication);
        model.addAttribute("videos",videoService.getVideos());
        return "index";
    }

    @PostMapping("/new-video")
    public String newVideo(@ModelAttribute NewVideo newVideo, Authentication authentication){
        videoService.create(newVideo, authentication.getName());
        return "redirect:/";
    }
    
    @GetMapping("/react")
    public String react() {
      return "react";   
    }

    @GetMapping("/multi-field-search")
    public String multiFieldSeach( @ModelAttribute VideoSearch videoSearch, Model model){
        List<VideoEntity> videosSearch= videoService.search(videoSearch);
        return "multi-field-search";
    }
    

    @PostMapping("/delete/videos/{videoId}")
    public String deleteVideo(@PathVariable Long videoId){  
        videoService.delete(videoId);
        return "redirect:/";

    }



}
