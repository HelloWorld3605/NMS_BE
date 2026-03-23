package com.assignment2_haipthe190750_be.controller;

import com.assignment2_haipthe190750_be.dto.request.CreateTagRequest;
import com.assignment2_haipthe190750_be.dto.response.ApiResponse;
import com.assignment2_haipthe190750_be.dto.response.TagDTO;
import com.assignment2_haipthe190750_be.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class TagController {
    private final TagService tagService;

    @GetMapping
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<List<TagDTO>>> getAllTags() {
        List<TagDTO> tags = tagService.getAllTags();
        return ResponseEntity.ok(ApiResponse.success(tags, "Tags retrieved successfully", tags.size()));
    }

    @GetMapping("/{tagID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<TagDTO>> getTagById(@PathVariable Integer tagID) {
        TagDTO tag = tagService.getTagById(tagID);
        return ResponseEntity.ok(ApiResponse.success(tag, "Tag retrieved successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<TagDTO>> createTag(@RequestBody CreateTagRequest request) {
        try {
            TagDTO tag = tagService.createTag(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(tag, "Tag created successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{tagID}")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<Void>> deleteTag(@PathVariable Integer tagID) {
        try {
            tagService.deleteTag(tagID);
            return ResponseEntity.ok(ApiResponse.success(null, "Tag deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('2')")
    public ResponseEntity<ApiResponse<List<TagDTO>>> searchTags(
            @RequestParam String keyword) {
        List<TagDTO> tags = tagService.searchTags(keyword);
        return ResponseEntity.ok(ApiResponse.success(tags, "Tags found", tags.size()));
    }
}

