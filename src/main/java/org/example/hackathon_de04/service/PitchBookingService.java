package org.example.hackathon_de04.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j


public class PitchBookingService {
    private final PitchBookingService pitchBookingService;

    //dung tool tim san
    private final PgVectorStore vectorStore;






}
