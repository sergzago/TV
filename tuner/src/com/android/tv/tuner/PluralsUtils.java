package com.android.tv.tuner;

import android.icu.text.MessageFormat;
import android.os.Build;

import androidx.annotation.RequiresApi;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@RequiresApi(api = Build.VERSION_CODES.N)
public class PluralsUtils {


    private static final String COUNT = "count";
    public static final String CONFLICT_PROGRAM_NAME_1 = "conflictProgramName_1";
    public static final String CONFLICT_PROGRAM_NAME_2 = "conflictProgramName_2";
    public static final String RECORDING_SIZE = "recording_size";
    public static final String SERIES_NAME = "seriesName";
    public static final String NUMBER_OF_CONFLICT_EPISODES ="numberOfConflictEpisodes";
    public static final String NUMBER_OF_CONFLICT_RECORDINGS = "numberOfConflictRecordings";
    public static final String END_TIME = "end_time";

    private static final Map<String, Object> arguments = new HashMap<>();

    public static String getStringFromMessageFormat(String resource, Object count) {
        MessageFormat messageFormat = new MessageFormat(resource, Locale.getDefault());
        arguments.clear();
        arguments.put(COUNT, count);
        return messageFormat.format(arguments);
    }


    public static String getStringFromMessageFormat(String resource, Object count,
                                                    String key1, Object value1) {
        MessageFormat messageFormat = new MessageFormat(resource, Locale.getDefault());
        arguments.clear();
        arguments.put(COUNT, count);
        arguments.put(key1, value1);
        return messageFormat.format(arguments);
    }

    public static String getStringFromMessageFormat(String resource, Object count,
                                                    String key1, Object value1,
                                                    String key2, Object value2) {
        MessageFormat messageFormat = new MessageFormat(resource, Locale.getDefault());
        arguments.clear();
        arguments.put(COUNT, count);
        arguments.put(key1, value1);
        arguments.put(key2, value2);
        return messageFormat.format(arguments);
    }
}
