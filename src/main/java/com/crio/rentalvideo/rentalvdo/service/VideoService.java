package com.crio.rentalvideo.rentalvdo.service;

import java.util.List;

import com.crio.rentalvideo.rentalvdo.model.Video;

public interface VideoService {
    List<Video> getAllVideos();

    Video getVideoById(Long id);

    Video createVideo(Video video);

    Video updateVideo(Long id, Video video);

    void deleteVideo(Long id);
}
