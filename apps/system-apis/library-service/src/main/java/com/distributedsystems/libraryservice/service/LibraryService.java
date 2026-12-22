package com.distributedsystems.libraryservice.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.distributedsystems.libraryservice.dto.LibraryRequestDto;
import com.distributedsystems.libraryservice.entity.Library;
import com.distributedsystems.libraryservice.enums.AcquisitionType;
import com.distributedsystems.libraryservice.exception.GameAlreadyInLibraryException;
import com.distributedsystems.libraryservice.repository.LibraryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibraryService {

    private final LibraryRepository repository;

    public List<Library> getUserLibrary(UUID userId) {
        return repository.findByUserId(userId);
    }

    public Library postUserLibrary(LibraryRequestDto request) {

        if (repository.existsByUserIdAndGameId(request.userId(), request.gameId())) {
            throw new GameAlreadyInLibraryException();
        }

        Library library = new Library();
        library.setUserId(request.userId());
        library.setGameId(request.gameId());
        library.setAcquisitionType(AcquisitionType.valueOf(request.acquisitionType()));

        return repository.save(library);
    }
}
