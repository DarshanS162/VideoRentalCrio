package com.crio.rentalvideo.rentalvdo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.crio.rentalvideo.rentalvdo.model.Video;
import com.crio.rentalvideo.rentalvdo.repository.VideoRepository;
import com.crio.rentalvideo.rentalvdo.service.VideoService;

@Service
public class VideoServiceImpl implements VideoService {
     @Autowired
    private VideoRepository videoRepository;

    @Override
    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    @Override
    public Video getVideoById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + id));
    }

    @Override
    public Video createVideo(Video video) {
        // default available = true already handled in entity
        return videoRepository.save(video);
    }

    @Override
    public Video updateVideo(Long id, Video updatedVideo) {

        Video existing = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + id));

        existing.setTitle(updatedVideo.getTitle());
        existing.setDirector(updatedVideo.getDirector());
        existing.setGenre(updatedVideo.getGenre());
        existing.setAvailable(updatedVideo.isAvailable());

        return videoRepository.save(existing);
    }

    @Override
    public void deleteVideo(Long id) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + id));

        videoRepository.delete(video);
    }
}
