package com.example.readinglog.data

import androidx.room.*

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val userId: Long = 0,
    val name: String // 예: 첫째, 둘째 등 다중 사용자 지원
)

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val isbn: String,
    val title: String,
    val author: String,
    val totalPages: Int = 0,
    val coverUrl: String? = null,
    val language: String = "EN", // "KO" (한글) 또는 "EN" (영어)
    val jsLevel: String = "",    // 예: "J3", "J5"
    val arLevel: String = ""     // 예: "3.2"
)

@Entity(
    tableName = "reading_logs",
    foreignKeys = [
        ForeignKey(entity = UserEntity::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = BookEntity::class, parentColumns = ["isbn"], childColumns = ["bookIsbn"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId"), Index("bookIsbn"), Index("readDate")]
)
data class ReadingLogEntity(
    @PrimaryKey(autoGenerate = true) val logId: Long = 0,
    val userId: Long,
    val bookIsbn: String,
    val readDate: String,        // "2026-12-13" 형식 (하루 여러 권 조회용)
    val recordType: String,      // "PAGES", "RANGE", "COMPLETE"
    val pagesRead: Int = 0,      // PAGES 방식일 때 읽은 쪽수
    val startPage: Int = 0,      // RANGE 방식일 때 시작 페이지
    val endPage: Int = 0,        // RANGE 방식일 때 종료 페이지
    val durationMinutes: Int?,   // 읽은 시간 (분 단위, 예: 30, 45 / 선택사항)
    val memo: String = ""
)

data class LogWithBook(
    @Embedded val log: ReadingLogEntity,
    @Relation(parentColumn = "bookIsbn", entityColumn = "isbn")
    val book: BookEntity
)
