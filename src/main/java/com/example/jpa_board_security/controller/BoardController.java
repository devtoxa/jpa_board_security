package com.example.jpa_board_security.controller;

import com.example.jpa_board_security.config.auth.PrincipalUser;
import com.example.jpa_board_security.dto.BoardDTO;
import com.example.jpa_board_security.dto.BoardRequestDTO;
import com.example.jpa_board_security.dto.BoardResponseDTO;
import com.example.jpa_board_security.entity.Board;
import com.example.jpa_board_security.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;

    //게시글 입력화면
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/insert")
    public String insert() {
        return "/board/boardInsert";
    }

    //글 추가
    @PostMapping("/insert")
    public ResponseEntity<Void> insert(@RequestBody BoardDTO boardDTO,
                                       @AuthenticationPrincipal
                                       PrincipalUser principalUser) {
        boardService.insert(boardDTO, principalUser);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/list")
    public String list(Model model, @PageableDefault(size = 5, sort = "num",
                               direction = Sort.Direction.DESC) Pageable pageable,
                       @RequestParam(required = false, defaultValue = "title") String field,
                       @RequestParam(required = false, defaultValue = "") String word) {
        Page<Board> lists = boardService.findAll(field, word,pageable);
        long count = boardService.count(field, word);
        model.addAttribute("boardList", lists);
        model.addAttribute("count", count);
        return "board/list";
    }

    @DeleteMapping("/delete/{boardNum}")
    @ResponseBody
    public ResponseEntity<Long> delete(@PathVariable("boardNum") Long num) {
        System.out.println(num);
        boardService.delete(num);
        return ResponseEntity.ok().body(num);

    }

    @GetMapping("/view/{num}")
    public String view(Model model, @PathVariable Long num) {
        BoardResponseDTO boardResponseDTO = boardService.findByNum(num);

        model.addAttribute("board", boardResponseDTO);
        return "board/boardView";
    }

    @GetMapping("update/{num}")
    public String update(@PathVariable Long num, Model model) {
        BoardResponseDTO boardResponseDTO = boardService.findByNum(num);
        model.addAttribute("board", boardResponseDTO);
        return "/board/boardUpdate";
    }

    @PutMapping("update/{num}")
    @ResponseBody
    public ResponseEntity<Long> update(@PathVariable Long num, @RequestBody BoardRequestDTO boardRequestDTO) {
        boardService.update(boardRequestDTO);
        return ResponseEntity.ok().body(num);
    }
}
