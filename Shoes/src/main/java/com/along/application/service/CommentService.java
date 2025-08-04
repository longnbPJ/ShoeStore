package com.along.application.service;

import com.along.application.entity.Comment;
import com.along.application.model.request.CreateCommentPostRequest;
import com.along.application.model.request.CreateCommentProductRequest;
import org.springframework.stereotype.Service;

@Service
public interface CommentService {
    Comment createCommentPost(CreateCommentPostRequest createCommentPostRequest,long userId);
    Comment createCommentProduct(CreateCommentProductRequest createCommentProductRequest, long userId);
}
