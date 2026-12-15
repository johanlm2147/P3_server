package com.cassconnect.server.service;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Information;
import com.cassconnect.server.repository.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ActivityCleanupService {

    private final ActivityRepository activityRepo;
    private final ParticipantsRepository participantsRepo;
    private final InformationTagRepository informationTagRepo;
    private final InfoPicRepository infoPicRepo;
    private final InformationRepository informationRepo;

    public ActivityCleanupService(ActivityRepository activityRepo,
                                  ParticipantsRepository participantsRepo,
                                  InformationTagRepository informationTagRepo,
                                  InfoPicRepository infoPicRepo,
                                  InformationRepository informationRepo) {
        this.activityRepo = activityRepo;
        this.participantsRepo = participantsRepo;
        this.informationTagRepo = informationTagRepo;
        this.infoPicRepo = infoPicRepo;
        this.informationRepo = informationRepo;
    }

    // every hour: delete activities that ended more than 1 day ago
    @Scheduled(cron = "0 0 * * * *")
    @Transactional
    public void deleteFinishedActivities() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(1);
        for (Activity activity : activityRepo.findByEndDateBefore(cutoff)) {
            deleteActivityCompletely(activity);
        }
    }

    // deletes an activity and everything linked to it, in the order MySQL needs
    @Transactional
    public void deleteActivityCompletely(Activity activity) {
        participantsRepo.deleteByActivity_ActivityId(activity.getActivityId());

        Information information = activity.getInformation();
        activityRepo.delete(activity);
        activityRepo.flush();

        if (information != null) {
            Long id = information.getInformationId();
            informationTagRepo.deleteByInformationInformationId(id);
            if (infoPicRepo.existsById(id)) {
                infoPicRepo.deleteById(id);
            }
            informationRepo.deleteById(id);
        }
    }
}
