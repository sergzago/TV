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

import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RenderersFactory;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

import java.util.ArrayList;

/**
 * Builds {@link Renderer} instances for use by a {@link MpegTsPlayerV2}
 * Default {@link RenderersFactory} implementation.
 * Uses {@link VideoRendererExoV2} for rendering
 */
public class RenderersFactoryExoV2 extends DefaultRenderersFactory {

    private static final String TAG = "RenderersFactoryExoV2";

    RenderersFactoryExoV2(Context context) {
        super(context);
    }

    /**
     * Builds video renderers for use by the player.
     *
     * @param context                     The {@link Context} associated with the player.
     * @param extensionRendererMode       The extension renderer mode.
     * @param mediaCodecSelector          A decoder selector.
     * @param drmSessionManager           An optional {@link DrmSessionManager}. May be null if
     *                                    the player will not be used for DRM protected playbacks.
     * @param playClearSamplesWithoutKeys Whether renderers are permitted to play clear regions of
     *                                    encrypted media prior to having obtained the keys
     *                                    necessary to decrypt encrypted regions of the media.
     * @param eventHandler                A handler associated with the main thread's looper.
     * @param eventListener               An event listener.
     * @param allowedVideoJoiningTimeMs   The maximum duration for which video renderers can
     *                                    attempt to seamlessly join an ongoing playback,
     *                                    in milliseconds.
     * @param out                         An array to which the built renderers should be appended.
     */
    @Override
    protected void buildVideoRenderers(
            Context context,
            @RenderersFactoryExoV2.ExtensionRendererMode int extensionRendererMode,
            MediaCodecSelector mediaCodecSelector,
            @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager,
            boolean playClearSamplesWithoutKeys,
            Handler eventHandler,
            VideoRendererEventListener eventListener,
            long allowedVideoJoiningTimeMs,
            ArrayList<Renderer> out) {
        out.add(
                new VideoRendererExoV2(
                        context,
                        eventHandler,
                        eventListener));
    }

    /**
     * Builds audio renderers for use by the player.
     *
     * @param context                     The {@link Context} associated with the player.
     * @param extensionRendererMode       The extension renderer mode.
     * @param mediaCodecSelector          A decoder selector.
     * @param drmSessionManager           An optional {@link DrmSessionManager}. May be null if
     *                                    the player will not be used for DRM protected playbacks.
     * @param playClearSamplesWithoutKeys Whether renderers are permitted to play clear regions of
     *                                    encrypted media prior to having obtained the keys
     *                                    necessary to decrypt encrypted regions of the media.
     * @param audioProcessors             An array of {@link AudioProcessor}s that will process
     *                                    PCM audio buffers before output. May be empty.
     * @param eventHandler                A handler to use when invoking event listeners and
     *                                    outputs.
     * @param eventListener               An event listener.
     * @param out                         An array to which the built renderers should be appended.
     */
    @Override
    protected void buildAudioRenderers(
            Context context,
            @DefaultRenderersFactory.ExtensionRendererMode int extensionRendererMode,
            MediaCodecSelector mediaCodecSelector,
            @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager,
            boolean playClearSamplesWithoutKeys,
            AudioProcessor[] audioProcessors,
            Handler eventHandler,
            AudioRendererEventListener eventListener,
            ArrayList<Renderer> out) {
        out.add(
                new AudioRendererExoV2(
                        context,
                        mediaCodecSelector,
                        eventHandler,
                        eventListener,
                        AudioCapabilities.getCapabilities(context),
                        audioProcessors));
    }

}
