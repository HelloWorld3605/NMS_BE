package com.assignment2_haipthe190750_be.service;

import com.assignment2_haipthe190750_be.dto.request.CreateTagRequest;
import com.assignment2_haipthe190750_be.dto.response.TagDTO;

import java.util.List;

public interface TagService {
    List<TagDTO> getAllTags();
    TagDTO getTagById(Integer tagID);
    TagDTO createTag(CreateTagRequest request);
    void deleteTag(Integer tagID);
    List<TagDTO> searchTags(String keyword);
}

