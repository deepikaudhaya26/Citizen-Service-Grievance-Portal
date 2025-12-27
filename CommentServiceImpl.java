package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepository;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public Comment addComment(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    @Override
    public Comment getCommentById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
    }

    @Override
    public Comment updateComment(Long id, Comment comment) {
        Comment existing = getCommentById(id);
        existing.setContent(comment.getContent());
        existing.setIsInternal(comment.getIsInternal());
        return commentRepository.save(existing);
    }
}











// package com.examly.springapp.service;

// import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import com.examly.springapp.model.Comment;
// import com.examly.springapp.repository.CommentRepository;

// @Service
// public class CommentServiceImpl implements CommentService {

//     @Autowired
//     private CommentRepository commentRepository;

//     @Override
//     public Comment addComment(Comment comment) {
//         return commentRepository.save(comment);
//     }

//     @Override
//     public List<Comment> getAllComments() {
//         return commentRepository.findAll();
//     }

//     @Override
//     public Comment getCommentById(Long id) {
//         return commentRepository.findById(id).orElse(null);
//     }

//     @Override
//     public Comment updateComment(Long id, Comment comment) {
//         Optional<Comment> existing = commentRepository.findById(id);
//         if (existing.isPresent()) {
//             Comment c = existing.get();
//             c.setContent(comment.getContent());
//             c.setIsInternal(comment.getIsInternal());
//             return commentRepository.save(c);
//         }
//         return null;
//     }
// }
