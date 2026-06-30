package com.spring.miniguestbook.service;

import com.spring.miniguestbook.dto.CreateGuestbook;
import com.spring.miniguestbook.dto.GuestbookResponse;
import com.spring.miniguestbook.dto.UpdateGuestbook;
import com.spring.miniguestbook.entity.Guestbook;
import com.spring.miniguestbook.repository.GuestbookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service

@RequiredArgsConstructor
public class GuestbookService {

    private final GuestbookRepository guestbookRepository;

    @Transactional
    public GuestbookResponse create(CreateGuestbook createGuestbook) {

        Guestbook guestbook = new Guestbook(
                createGuestbook.getName(),
                createGuestbook.getMessage()
        );

        Guestbook savedGuestbook = guestbookRepository.save(guestbook);

        GuestbookResponse guestbookResponse = new GuestbookResponse(
                savedGuestbook.getId(),
                savedGuestbook.getName(),
                savedGuestbook.getMessage(),
                savedGuestbook.getCreatedAt(),
                savedGuestbook.getModifiedAt()
        );

        return guestbookResponse;
    }

    @Transactional(readOnly = true)
    public List<GuestbookResponse> findAll()

    {
        List<GuestbookResponse> guestbookResponseList = new ArrayList<>();

        List<Guestbook> guestbookList = guestbookRepository.findAll();
        for (Guestbook guestbook : guestbookList) {
            GuestbookResponse guestbookResponse = new GuestbookResponse(
                    guestbook.getId(),
                    guestbook.getName(),
                    guestbook.getMessage(),
                    guestbook.getCreatedAt(),
                    guestbook.getModifiedAt()
            );

            guestbookResponseList.add(guestbookResponse);
        }

        return guestbookResponseList;
    }

    @Transactional(readOnly = true)
    public GuestbookResponse findOne(Long id) {
        Guestbook guestbook = getOrThrow(id);

        GuestbookResponse guestbookResponse = new GuestbookResponse(
                guestbook.getId(),
                guestbook.getName(),
                guestbook.getMessage(),
                guestbook.getCreatedAt(),
                guestbook.getModifiedAt()
        );

        return guestbookResponse;
    }


    @Transactional
    public GuestbookResponse update(Long id, UpdateGuestbook updateGuestbook) {
        Guestbook guestbook = getOrThrow(id);

        guestbook.update(
                updateGuestbook.getName(),
                updateGuestbook.getMessage()
        );

        Guestbook updatedGuestbook = guestbookRepository.save(guestbook);

        GuestbookResponse guestbookResponse = new GuestbookResponse(
                updatedGuestbook.getId(),
                updatedGuestbook.getName(),
                updatedGuestbook.getMessage(),
                updatedGuestbook.getCreatedAt(),
                updatedGuestbook.getModifiedAt()
        );

        return guestbookResponse;
    }

    @Transactional
    public void delete(Long id){
        Guestbook guestbook = getOrThrow(id);
        guestbookRepository.delete(guestbook);
    }

    private Guestbook getOrThrow(Long id){
        return guestbookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "방명록을 찾을 수 없어요: " + id));

    }

}

