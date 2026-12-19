package com.woocurlee.bookviewadmin.service

import com.woocurlee.bookviewadmin.domain.Review
import com.woocurlee.bookviewadmin.domain.Status
import com.woocurlee.bookviewadmin.repository.ReviewRepository
import java.util.Optional
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class AdminReviewServiceTest {
    @Test
    fun `차단과 해제는 리뷰 전체를 저장하지 않고 상태만 갱신한다`() {
        val repository: ReviewRepository = mock()
        val service = AdminReviewService(repository, mock(), mock())
        for ((before, after) in listOf(Status.ACTIVE to Status.BLOCK, Status.BLOCK to Status.ACTIVE)) {
            whenever(repository.findById("review")).thenReturn(Optional.of(Review(id = "review", status = before)))
            whenever(repository.changeStatus("review", before, after)).thenReturn(1L)
            assertEquals(after, service.toggleStatus("review", "테스트").status)
            verify(repository).changeStatus("review", before, after)
        }
        verify(repository, never()).save(any<Review>())
    }
}
