package com.max.blog.controllers;

import com.max.blog.domain.dtos.TagsResponse;
import com.max.blog.domain.entities.Tag;
import com.max.blog.mappers.TagMapper;
import com.max.blog.services.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;
    private final TagMapper tagMapper;

    @GetMapping
    public ResponseEntity<List<TagsResponse>> getAllTags() {
       List<Tag> tags = tagService.getTags();
       List<TagsResponse> tagsResponses = tags.stream().map(tagMapper::toTagResponse).toList();
       return ResponseEntity.ok(tagsResponses);
    }
}
