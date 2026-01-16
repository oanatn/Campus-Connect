package com.oana.campusconnect.services;

import com.oana.campusconnect.exceptions.NotFoundException;
import com.oana.campusconnect.models.Report;
import com.oana.campusconnect.models.Post;
import com.oana.campusconnect.repositories.ReportRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReportServiceTest {

    @Mock
    private ReportRepository reportRepository;

    @Mock
    private PostService postService;

    @Mock
    private UserService userService;

    @Mock
    private CommentService commentService;

    @InjectMocks
    private ReportService reportService;

    @Test
    void createReport_shouldThrowWhenPostDoesNotExist() {
        long senderId = 1L;
        long targetPostId = 999L;
        String targetType = "POST";
        String reason = "spam";

        when(postService.findById(targetPostId))
                .thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () ->
                reportService.createReport(senderId, targetType, targetPostId, reason)
        );
    }

    @Test
    void createReport_shouldCreateReportForExistingPost() throws NotFoundException {
        long senderId = 1L;
        long targetPostId = 10L;
        String targetType = "POST";
        String reason = "offensive";

        Post dummyPost = new Post(
                targetPostId,
                2L,
                "Title",
                "Content",
                LocalDateTime.now(),
                LocalDateTime.now(),
                "Math",
                "General"
        );

        when(postService.findById(targetPostId))
                .thenReturn(Optional.of(dummyPost));

        when(reportRepository.save(org.mockito.Mockito.any(Report.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Report r = reportService.createReport(senderId, targetType, targetPostId, reason);

        assertNotNull(r);
        assertEquals(senderId, r.getSenderID());
        assertEquals(targetPostId, r.getTargetID());
        assertEquals(reason, r.getReason());
        assertEquals("OPEN", r.getStatus());
    }
}
