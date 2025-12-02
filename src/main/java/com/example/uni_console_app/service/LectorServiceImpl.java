package com.example.uni_console_app.service;
import com.example.uni_console_app.domain.Lector;
import com.example.uni_console_app.repository.LectorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LectorServiceImpl implements LectorService {
    private final LectorRepository lectorRepository;

    @Override
    public List<String> globalSearch(String template){
        List<Lector> lectors = lectorRepository.findByNameContainingIgnoreCase(template);
        return lectors.stream()
                .map(Lector::getName)
                .toList();
    }

}
