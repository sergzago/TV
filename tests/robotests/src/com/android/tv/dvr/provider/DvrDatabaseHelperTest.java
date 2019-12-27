/*
 * Copyright (C) 2019 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.tv.dvr.provider;

import static com.google.common.truth.Truth.assertThat;

import android.os.Build.VERSION_CODES;

import com.android.tv.dvr.data.ScheduledRecording;
import com.android.tv.dvr.data.SeriesRecording;
import com.android.tv.dvr.provider.DvrContract.Schedules;
import com.android.tv.dvr.provider.DvrContract.SeriesRecordings;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

/** Tests for {@link DvrDatabaseHelper} */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = VERSION_CODES.N)
public class DvrDatabaseHelperTest {

    @Test
    public void testSqlCreateSchedules() {
        assertThat(DvrDatabaseHelper.SQL_CREATE_SCHEDULES).isEqualTo(
                "CREATE TABLE "
                        + Schedules.TABLE_NAME
                        + "("
                        + Schedules._ID
                        + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + Schedules.COLUMN_PRIORITY
                        + " INTEGER DEFAULT "
                        + ScheduledRecording.DEFAULT_PRIORITY
                        + ","
                        + Schedules.COLUMN_TYPE
                        + " TEXT NOT NULL,"
                        + Schedules.COLUMN_INPUT_ID
                        + " TEXT NOT NULL,"
                        + Schedules.COLUMN_CHANNEL_ID
                        + " INTEGER NOT NULL,"
                        + Schedules.COLUMN_PROGRAM_ID
                        + " INTEGER,"
                        + Schedules.COLUMN_PROGRAM_TITLE
                        + " TEXT,"
                        + Schedules.COLUMN_START_TIME_UTC_MILLIS
                        + " INTEGER NOT NULL,"
                        + Schedules.COLUMN_END_TIME_UTC_MILLIS
                        + " INTEGER NOT NULL,"
                        + Schedules.COLUMN_SEASON_NUMBER
                        + " TEXT,"
                        + Schedules.COLUMN_EPISODE_NUMBER
                        + " TEXT,"
                        + Schedules.COLUMN_EPISODE_TITLE
                        + " TEXT,"
                        + Schedules.COLUMN_PROGRAM_DESCRIPTION
                        + " TEXT,"
                        + Schedules.COLUMN_PROGRAM_LONG_DESCRIPTION
                        + " TEXT,"
                        + Schedules.COLUMN_PROGRAM_POST_ART_URI
                        + " TEXT,"
                        + Schedules.COLUMN_PROGRAM_THUMBNAIL_URI
                        + " TEXT,"
                        + Schedules.COLUMN_STATE
                        + " TEXT NOT NULL,"
                        + Schedules.COLUMN_FAILED_REASON
                        + " TEXT,"
                        + Schedules.COLUMN_SERIES_RECORDING_ID
                        + " INTEGER,"
                        + "FOREIGN KEY("
                        + Schedules.COLUMN_SERIES_RECORDING_ID
                        + ") "
                        + "REFERENCES "
                        + SeriesRecordings.TABLE_NAME
                        + "("
                        + SeriesRecordings._ID
                        + ") "
                        + "ON UPDATE CASCADE ON DELETE SET NULL);"
        );
    }

    @Test
    public void testSqlDropSchedules() {
        assertThat(DvrDatabaseHelper.SQL_DROP_SCHEDULES).isEqualTo(
                "DROP TABLE IF EXISTS " + Schedules.TABLE_NAME
        );
    }

    @Test
    public void testSqlCreateSeriesRecordings() {
        assertThat(DvrDatabaseHelper.SQL_CREATE_SERIES_RECORDINGS).isEqualTo(
                "CREATE TABLE "
                        + SeriesRecordings.TABLE_NAME
                        + "("
                        + SeriesRecordings._ID
                        + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + SeriesRecordings.COLUMN_PRIORITY
                        + " INTEGER DEFAULT "
                        + SeriesRecording.DEFAULT_PRIORITY
                        + ","
                        + SeriesRecordings.COLUMN_TITLE
                        + " TEXT NOT NULL,"
                        + SeriesRecordings.COLUMN_SHORT_DESCRIPTION
                        + " TEXT,"
                        + SeriesRecordings.COLUMN_LONG_DESCRIPTION
                        + " TEXT,"
                        + SeriesRecordings.COLUMN_INPUT_ID
                        + " TEXT NOT NULL,"
                        + SeriesRecordings.COLUMN_CHANNEL_ID
                        + " INTEGER NOT NULL,"
                        + SeriesRecordings.COLUMN_SERIES_ID
                        + " TEXT NOT NULL,"
                        + SeriesRecordings.COLUMN_START_FROM_SEASON
                        + " INTEGER DEFAULT "
                        + SeriesRecordings.THE_BEGINNING
                        + ","
                        + SeriesRecordings.COLUMN_START_FROM_EPISODE
                        + " INTEGER DEFAULT "
                        + SeriesRecordings.THE_BEGINNING
                        + ","
                        + SeriesRecordings.COLUMN_CHANNEL_OPTION
                        + " TEXT DEFAULT "
                        + SeriesRecordings.OPTION_CHANNEL_ONE
                        + ","
                        + SeriesRecordings.COLUMN_CANONICAL_GENRE
                        + " TEXT,"
                        + SeriesRecordings.COLUMN_POSTER_URI
                        + " TEXT,"
                        + SeriesRecordings.COLUMN_PHOTO_URI
                        + " TEXT,"
                        + SeriesRecordings.COLUMN_STATE
                        + " TEXT);"
        );
    }

    @Test
    public void testSqlDropSeriesRecordings() {
        assertThat(DvrDatabaseHelper.SQL_DROP_SERIES_RECORDINGS).isEqualTo(
                "DROP TABLE IF EXISTS " + SeriesRecordings.TABLE_NAME
        );
    }
}
