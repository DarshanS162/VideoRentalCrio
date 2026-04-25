package com.crio.rentalvideo.rentalvdo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crio.rentalvideo.rentalvdo.model.Video;

public interface VideoRepository extends JpaRepository<Video, Long> {

    
}
