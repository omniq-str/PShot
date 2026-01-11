package com.riseupgames.proshot2.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.VideoView;

/* loaded from: classes.dex */
public class ProShotVideoView extends VideoView {

    /* renamed from: a, reason: collision with root package name */
    private a f4358a;

    public interface a {
        void a();

        void b();
    }

    public ProShotVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void pause() {
        super.pause();
        a aVar = this.f4358a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void setPlayPauseListener(a aVar) {
        this.f4358a = aVar;
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void start() {
        super.start();
        a aVar = this.f4358a;
        if (aVar != null) {
            aVar.a();
        }
    }
}
