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

package com.android.tv.tuner.exoplayer2;

import android.content.Context;
import android.os.Handler;

import androidx.annotation.Nullable;

import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.MediaCodecAudioRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;

import java.lang.reflect.Field;

/**
 * Subclasses {@link MediaCodecAudioRenderer} to customize minor behaviors.
 *
 * <p>This class changes two behaviors from {@link MediaCodecAudioRenderer}:
 *
 * <ul>
 * <li>Prefer software decoders for sub-HD streams.
 * <li>Prevents the rendering of the first frame when audio can start playing before the first
 * video key frame's presentation timestamp.
 * </ul>
 */
public class AudioRendererExoV2 extends MediaCodecAudioRenderer {
    private static final String TAG = "MpegTsAudioTrackRender";

//    private static final String SOFTWARE_DECODER_NAME_PREFIX = "OMX.google.";

    private static Field sRenderedFirstFrameField;

    static {
        // Remove the reflection below once b/31223646 is resolved.
        try {
            // TODO: Remove this workaround by using public notification mechanisms.
            sRenderedFirstFrameField =
                    MediaCodecAudioRenderer.class.getDeclaredField("renderedFirstFrame");
            sRenderedFirstFrameField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            // Null-checking for {@code sRenderedFirstFrameField} will do the error handling.
        }
    }

    /**
     * Creates an instance.
     *
     * @param context  A context.
     * @param handler  The handler to use when delivering events to {@code eventListener}. May be
     *                 null if delivery of events is not required.
     * @param listener The listener of events. May be null if delivery of events is not required.
     * @param audioCapabilities The audio capabilities for playback on this device.
     *                          May be null if the default capabilities (no encoded audio
     *                          passthrough support) should be assumed.
     * @param audioProcessors Optional {@link AudioProcessor}s that will process PCM audio before
     *                       output.
     */
    AudioRendererExoV2(
            Context context,
            MediaCodecSelector mediaCodecSelector,
            @Nullable Handler handler,
            @Nullable AudioRendererEventListener listener,
            @Nullable AudioCapabilities audioCapabilities,
            AudioProcessor... audioProcessors) {
        super(context, mediaCodecSelector, null, false, handler, listener,
                audioCapabilities, audioProcessors);
    }
}
