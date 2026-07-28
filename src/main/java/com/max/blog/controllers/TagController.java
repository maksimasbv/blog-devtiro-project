package com.max.blog.controllers;

import com.max.blog.domain.dtos.CreateTagsRequests;
import com.max.blog.domain.dtos.TagDto;
import com.max.blog.domain.entities.Tag;
import com.max.blog.mappers.TagMapper;
import com.max.blog.services.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;
    private final TagMapper tagMapper;

    @GetMapping
    public ResponseEntity<List<TagDto>> getAllTags() {
       List<Tag> tags = tagService.getTags();
       List<TagDto> tagsRespons = tags.stream().map(tagMapper::toTagResponse).toList();
       return ResponseEntity.ok(tagsRespons);
    }

    @PostMapping
    public ResponseEntity<List<TagDto>> createTags(@RequestBody CreateTagsRequests createTagsRequests) {
        List<Tag> savedTags = tagService.createTags(createTagsRequests.getNames());
        List<TagDto> createdTagResponses = savedTags.stream().map(tagMapper::toTagResponse).toList();
        return new ResponseEntity<>(createdTagResponses, HttpStatus.CREATED);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleTag(@PathVariable UUID id) {
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}
