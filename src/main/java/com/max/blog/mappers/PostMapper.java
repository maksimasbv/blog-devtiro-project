package com.max.blog.mappers;

import com.max.blog.domain.CreatePostRequest;
import com.max.blog.domain.UpdatePostRequest;
import com.max.blog.domain.dtos.CreatePostRequestDto;
import com.max.blog.domain.dtos.PostDto;
import com.max.blog.domain.dtos.UpdatePostRequestDto;
import com.max.blog.domain.entities.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {

    @Mapping(target = "author", source = "author")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "tags", source = "tags")
    PostDto toDto(Post post);

    CreatePostRequest toCreatePostRequest(CreatePostRequestDto dto);

    UpdatePostRequest toUpdatePostRequest(UpdatePostRequestDto dto);
}
