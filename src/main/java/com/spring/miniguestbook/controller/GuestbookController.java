package com.spring.miniguestbook.controller;

import com.spring.miniguestbook.dto.CreateGuestbook;
import com.spring.miniguestbook.dto.GuestbookResponse;
import com.spring.miniguestbook.dto.UpdateGuestbook;
import com.spring.miniguestbook.service.GuestbookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/guestbook")
public class GuestbookController {

    private final GuestbookService guestbookService;

    @PostMapping
    public ResponseEntity<GuestbookResponse> create(@RequestBody CreateGuestbook createGuestbook){
        GuestbookResponse saved = guestbookService.create(createGuestbook);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<GuestbookResponse>> findAll(){
        List<GuestbookResponse> responseList = guestbookService.findAll();
        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuestbookResponse> findOne(@PathVariable Long id) {
        GuestbookResponse response = guestbookService.findOne(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GuestbookResponse> update(@PathVariable Long id, @RequestBody UpdateGuestbook updateGuestbook){
        GuestbookResponse guestbookResponse = guestbookService.update(id, updateGuestbook);
        return ResponseEntity.ok(guestbookResponse);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        guestbookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
