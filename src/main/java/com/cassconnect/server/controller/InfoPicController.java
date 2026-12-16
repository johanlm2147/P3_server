package com.cassconnect.server.controller;

import com.cassconnect.server.entity.InfoPic;
import com.cassconnect.server.entity.Information;
import com.cassconnect.server.repository.InfoPicRepository;
import com.cassconnect.server.repository.InformationRepository;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URLConnection;

@RestController
@RequestMapping("/api/infopic")
@CrossOrigin(origins = "http://localhost:5173")
public class InfoPicController {

    private final InfoPicRepository repo;
    private final InformationRepository informationRepo;

    public InfoPicController(InfoPicRepository repo, InformationRepository informationRepo) {
        this.repo = repo;
        this.informationRepo = informationRepo;
    }

    // Uploads a picture for an information entry
    @PostMapping("/{informationId}")
    public ResponseEntity<Void> createInfoPic(@PathVariable Long informationId,
                                              @RequestParam("file") MultipartFile file) throws IOException {
        Information information = informationRepo.findById(informationId)
                .orElseThrow(() -> new RuntimeException("Information not found"));

        InfoPic infoPic = new InfoPic();
        infoPic.setInformation(information);
        infoPic.setInfoPic(file.getBytes());
        repo.save(infoPic);

        return ResponseEntity.ok().build();
    }

    // Gets the picture for an information entry
    //muligvis ændres afhænigt af hvordan vi gør med billeder
    @GetMapping("/{informationId}")
    public ResponseEntity<byte[]> getInfoPic(@PathVariable Long informationId) throws IOException {
        InfoPic infoPic = repo.findById(informationId).orElse(null);

        // no picture uploaded: answer "nothing here" instead of crashing
        if (infoPic == null || infoPic.getInfoPic() == null || infoPic.getInfoPic().length == 0) {
            return ResponseEntity.noContent().build();
        }

        byte[] bytes = infoPic.getInfoPic();

        //works out which kind of picture it is
        String contentType = URLConnection.guessContentTypeFromStream(new ByteArrayInputStream(bytes));
        MediaType mediaType = contentType != null
                ? MediaType.parseMediaType(contentType)
                : MediaType.APPLICATION_OCTET_STREAM;

        return ResponseEntity.ok().contentType(mediaType).body(bytes);
    }

    // Replaces the picture for an information entry (creates it if there was none)
    @PutMapping("/{informationId}")
    public ResponseEntity<Void> updateInfoPic(@PathVariable Long informationId,
                                              @RequestParam("file") MultipartFile file) throws IOException {
        InfoPic infoPic = repo.findById(informationId).orElse(null);

        if (infoPic == null) {
            Information information = informationRepo.findById(informationId)
                    .orElseThrow(() -> new RuntimeException("Information not found"));
            infoPic = new InfoPic();
            infoPic.setInformation(information);
        }

        infoPic.setInfoPic(file.getBytes());
        repo.save(infoPic);

        return ResponseEntity.ok().build();
    }

    // Removes the picture for an information entry
    @DeleteMapping("/{informationId}")
    public void deleteInfoPic(@PathVariable Long informationId) {
        repo.deleteById(informationId);
    }

}
