package com.example.jpa_board_security.controller;

import com.example.jpa_board_security.config.auth.PrincipalUser;
import com.example.jpa_board_security.entity.Board;
import com.example.jpa_board_security.entity.Comment;
import com.example.jpa_board_security.service.CommentService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Controller
@RequestMapping("/reply")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    //댓글전체보기
    @GetMapping("commentList/{boardNum}")
    @ResponseBody
    public HashMap<String, Object> list(@PathVariable("boardNum") long bnum) {
        List<Comment> comments = commentService.findByAll(bnum);
        long count = commentService.count(bnum);
        HashMap<String, Object> hm = new HashMap<>();
        hm.put("carr", comments);
        hm.put("count", count);
        return hm;
    }


    //댓글추가
    @PostMapping("commentInsert/{bnum}")
    @ResponseBody
    public ResponseEntity<String> insert(@PathVariable long bnum,
                                         @RequestBody Comment comment,
                                         PrincipalUser principalUser) {
        //bnum , user_id, content ==> jpa_comment에서 보면

        comment.setUser(principalUser.getUser());
        Board b = new Board();
        b.setNum(bnum);
        comment.setBoard(b);
        commentService.save(comment);
        return new ResponseEntity<String>("ok", HttpStatus.OK);


    }
    @ResponseBody
    @DeleteMapping("delete/{id}")
    public ResponseEntity<Comment> delete(@PathVariable long cnum){
        Comment comment  = commentService.deleteByCnum(cnum);
        return   new ResponseEntity<Comment>(comment, HttpStatus.OK);
    }
}

