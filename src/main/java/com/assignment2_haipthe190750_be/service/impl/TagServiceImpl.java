package com.assignment2_haipthe190750_be.service.impl;

import com.assignment2_haipthe190750_be.dto.request.CreateTagRequest;
import com.assignment2_haipthe190750_be.dto.response.TagDTO;
import com.assignment2_haipthe190750_be.entity.Tag;
import com.assignment2_haipthe190750_be.repository.TagRepository;
import com.assignment2_haipthe190750_be.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {
    private final TagRepository tagRepository;

    @Override
    public List<TagDTO> getAllTags() {
        return tagRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public TagDTO getTagById(Integer tagID) {
        Tag tag = tagRepository.findById(tagID)
                .orElseThrow(() -> new RuntimeException("Tag not found: " + tagID));
        return convertToDTO(tag);
    }

    @Override
    public TagDTO createTag(CreateTagRequest request) {
        Tag tag = Tag.builder()
                .tagName(request.getTagName())
                .build();

        Tag savedTag = tagRepository.save(tag);
        return convertToDTO(savedTag);
    }

    @Override
    public void deleteTag(Integer tagID) {
        tagRepository.deleteById(tagID);
    }

    @Override
    public List<TagDTO> searchTags(String keyword) {
        return tagRepository.searchByName(keyword).stream()
                .map(this::convertToDTO)
                .toList();
    }

    private TagDTO convertToDTO(Tag tag) {
        return TagDTO.builder()
                .tagID(tag.getTagID())
                .tagName(tag.getTagName())
                .build();
    }
}

