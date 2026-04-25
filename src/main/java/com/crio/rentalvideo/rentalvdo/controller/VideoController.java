package com.crio.rentalvideo.rentalvdo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crio.rentalvideo.rentalvdo.model.Video;
import com.crio.rentalvideo.rentalvdo.service.VideoService;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @GetMapping
    public List<Video> getAllVideos() {
        return videoService.getAllVideos();
    }

    //  Get video by ID (authenticated users)
    @GetMapping("/{id}")
    public Video getVideoById(@PathVariable Long id) {
        return videoService.getVideoById(id);
    }

    //  ADMIN only
    @PostMapping("/admin")
    public Video createVideo(@RequestBody Video video) {
        return videoService.createVideo(video);
    }

    //  ADMIN only
    @PutMapping("/admin/{id}")
    public Video updateVideo(@PathVariable Long id,
                             @RequestBody Video video) {
        return videoService.updateVideo(id, video);
    }

    //  ADMIN only
    @DeleteMapping("/admin/{id}")
    public String deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return "Video deleted successfully";
    }
}
