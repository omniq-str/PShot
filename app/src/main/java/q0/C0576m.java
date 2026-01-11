package q0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import t0.AbstractC0641b;
import t0.C0648i;
import t0.InterfaceC0640a;

/* renamed from: q0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0576m {

    /* renamed from: h, reason: collision with root package name */
    private static final boolean f7129h = false;

    /* renamed from: a, reason: collision with root package name */
    private final int f7131a;

    /* renamed from: b, reason: collision with root package name */
    private b f7132b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC0640a f7133c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC0640a f7134d;

    /* renamed from: e, reason: collision with root package name */
    private final MediaFormat f7135e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f7127f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final String f7128g = "EncoderWrapper";

    /* renamed from: i, reason: collision with root package name */
    private static final int f7130i = 1;

    /* renamed from: q0.m$a */
    public static final class a {
        public /* synthetic */ a(B0.e eVar) {
            this();
        }

        public final String a() {
            return C0576m.f7128g;
        }

        public final boolean b() {
            return C0576m.f7129h;
        }

        private a() {
        }
    }

    /* renamed from: q0.m$b */
    private static final class b extends Thread {

        /* renamed from: a, reason: collision with root package name */
        private final MediaCodec f7136a;

        /* renamed from: b, reason: collision with root package name */
        private MediaFormat f7137b;

        /* renamed from: c, reason: collision with root package name */
        private MediaCodec.BufferInfo f7138c;

        /* renamed from: d, reason: collision with root package name */
        private MediaMuxer f7139d;

        /* renamed from: e, reason: collision with root package name */
        private final int f7140e;

        /* renamed from: f, reason: collision with root package name */
        private int f7141f;

        /* renamed from: g, reason: collision with root package name */
        private a f7142g;

        /* renamed from: h, reason: collision with root package name */
        private int f7143h;

        /* renamed from: i, reason: collision with root package name */
        private final Object f7144i;

        /* renamed from: j, reason: collision with root package name */
        private volatile boolean f7145j;

        /* renamed from: q0.m$b$a */
        public static final class a extends Handler {

            /* renamed from: c, reason: collision with root package name */
            private static final int f7147c = 0;

            /* renamed from: a, reason: collision with root package name */
            private final WeakReference f7149a;

            /* renamed from: b, reason: collision with root package name */
            public static final C0061a f7146b = new C0061a(null);

            /* renamed from: d, reason: collision with root package name */
            private static final int f7148d = 1;

            /* renamed from: q0.m$b$a$a, reason: collision with other inner class name */
            public static final class C0061a {
                public /* synthetic */ C0061a(B0.e eVar) {
                    this();
                }

                public final int a() {
                    return a.f7147c;
                }

                public final int b() {
                    return a.f7148d;
                }

                private C0061a() {
                }
            }

            public a(b bVar) {
                B0.i.e(bVar, "et");
                this.f7149a = new WeakReference(bVar);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                B0.i.e(message, "msg");
                int i2 = message.what;
                a aVar = C0576m.f7127f;
                if (aVar.b()) {
                    Log.v(aVar.a(), "EncoderHandler: what=" + i2);
                }
                b bVar = (b) this.f7149a.get();
                if (bVar == null) {
                    Log.w(aVar.a(), "EncoderHandler.handleMessage: weak ref is null");
                    return;
                }
                if (i2 == f7147c) {
                    bVar.b();
                    return;
                }
                if (i2 != f7148d) {
                    throw new RuntimeException("unknown message " + i2);
                }
                try {
                    bVar.e();
                } catch (IllegalStateException e2) {
                    Log.w(C0576m.f7127f.a(), "Encoder illegal state exception while shutting down", e2);
                }
            }
        }

        public b(MediaCodec mediaCodec, FileDescriptor fileDescriptor, int i2) {
            B0.i.e(mediaCodec, "mediaCodec");
            B0.i.e(fileDescriptor, "outputFile");
            this.f7136a = mediaCodec;
            this.f7138c = new MediaCodec.BufferInfo();
            this.f7139d = new MediaMuxer(fileDescriptor, 0);
            this.f7140e = i2;
            this.f7141f = -1;
            this.f7144i = new Object();
        }

        public final boolean a() {
            boolean z2 = false;
            while (true) {
                int iDequeueOutputBuffer = this.f7136a.dequeueOutputBuffer(this.f7138c, 0L);
                if (iDequeueOutputBuffer == -1) {
                    break;
                }
                if (iDequeueOutputBuffer == -2) {
                    this.f7137b = this.f7136a.getOutputFormat();
                    Log.d(C0576m.f7127f.a(), "encoder output format changed: " + this.f7137b);
                } else if (iDequeueOutputBuffer < 0) {
                    Log.w(C0576m.f7127f.a(), "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                } else {
                    ByteBuffer outputBuffer = this.f7136a.getOutputBuffer(iDequeueOutputBuffer);
                    if (outputBuffer == null) {
                        throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                    }
                    if ((this.f7138c.flags & 2) != 0) {
                        a aVar = C0576m.f7127f;
                        if (aVar.b()) {
                            Log.d(aVar.a(), "ignoring BUFFER_FLAG_CODEC_CONFIG");
                        }
                        this.f7138c.size = 0;
                    }
                    MediaCodec.BufferInfo bufferInfo = this.f7138c;
                    if (bufferInfo.size != 0) {
                        outputBuffer.position(bufferInfo.offset);
                        MediaCodec.BufferInfo bufferInfo2 = this.f7138c;
                        outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                        if (this.f7141f == -1) {
                            MediaMuxer mediaMuxer = this.f7139d;
                            MediaFormat mediaFormat = this.f7137b;
                            B0.i.b(mediaFormat);
                            this.f7141f = mediaMuxer.addTrack(mediaFormat);
                            this.f7139d.setOrientationHint(this.f7140e);
                            this.f7139d.start();
                            Log.d(C0576m.f7127f.a(), "Started media muxer");
                        }
                        this.f7139d.writeSampleData(this.f7141f, outputBuffer, this.f7138c);
                        a aVar2 = C0576m.f7127f;
                        if (aVar2.b()) {
                            String strA = aVar2.a();
                            MediaCodec.BufferInfo bufferInfo3 = this.f7138c;
                            Log.d(strA, "sent " + bufferInfo3.size + " bytes to muxer, ts=" + bufferInfo3.presentationTimeUs);
                        }
                        z2 = true;
                    }
                    this.f7136a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    if ((this.f7138c.flags & 4) != 0) {
                        Log.w(C0576m.f7127f.a(), "reached end of stream unexpectedly");
                        break;
                    }
                }
            }
            return z2;
        }

        public final void b() {
            a aVar = C0576m.f7127f;
            if (aVar.b()) {
                Log.d(aVar.a(), "frameAvailable");
            }
            if (a()) {
                synchronized (this.f7144i) {
                    this.f7143h++;
                    this.f7144i.notify();
                    C0648i c0648i = C0648i.f7441a;
                }
            }
        }

        public final a c() {
            synchronized (this.f7144i) {
                if (!this.f7145j) {
                    throw new RuntimeException("not ready");
                }
                C0648i c0648i = C0648i.f7441a;
            }
            a aVar = this.f7142g;
            B0.i.b(aVar);
            return aVar;
        }

        public final void d(FileDescriptor fileDescriptor) {
            B0.i.e(fileDescriptor, "outputFile");
            synchronized (this.f7144i) {
                this.f7139d.stop();
                this.f7139d.release();
                this.f7138c = new MediaCodec.BufferInfo();
                this.f7139d = new MediaMuxer(fileDescriptor, 0);
                this.f7141f = -1;
                C0648i c0648i = C0648i.f7441a;
            }
        }

        public final void e() {
            a aVar = C0576m.f7127f;
            if (aVar.b()) {
                Log.d(aVar.a(), "shutdown");
            }
            Looper looperMyLooper = Looper.myLooper();
            B0.i.b(looperMyLooper);
            looperMyLooper.quit();
            this.f7139d.stop();
            this.f7139d.release();
        }

        public final void f() {
            synchronized (this.f7144i) {
                while (this.f7143h < 1) {
                    try {
                        this.f7144i.wait();
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
                C0648i c0648i = C0648i.f7441a;
            }
            Log.d(C0576m.f7127f.a(), "Waited for first frame");
        }

        public final void g() {
            synchronized (this.f7144i) {
                while (!this.f7145j) {
                    try {
                        this.f7144i.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                C0648i c0648i = C0648i.f7441a;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f7142g = new a(this);
            a aVar = C0576m.f7127f;
            Log.d(aVar.a(), "encoder thread ready");
            synchronized (this.f7144i) {
                this.f7145j = true;
                this.f7144i.notify();
                C0648i c0648i = C0648i.f7441a;
            }
            Looper.loop();
            synchronized (this.f7144i) {
                this.f7145j = false;
                this.f7142g = null;
            }
            Log.d(aVar.a(), "looper quit");
        }
    }

    /* renamed from: q0.m$c */
    static final class c extends B0.j implements A0.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7150b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(0);
            this.f7150b = str;
        }

        @Override // A0.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public final MediaCodec a() throws IOException {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.f7150b);
            B0.i.d(mediaCodecCreateEncoderByType, "createEncoderByType(...)");
            return mediaCodecCreateEncoderByType;
        }
    }

    /* renamed from: q0.m$d */
    static final class d extends B0.j implements A0.a {
        d() {
            super(0);
        }

        @Override // A0.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public final Surface a() {
            Log.e("MADE", "MADE INPUT SURFACE");
            Surface surfaceCreateInputSurface = C0576m.this.f().createInputSurface();
            B0.i.d(surfaceCreateInputSurface, "createInputSurface(...)");
            return surfaceCreateInputSurface;
        }
    }

    public C0576m(int i2, int i3, int i4, int i5, int i6, String str, int i7, FileDescriptor fileDescriptor) {
        B0.i.e(str, "mimeType");
        B0.i.e(fileDescriptor, "outputFile");
        this.f7131a = i6;
        this.f7133c = AbstractC0641b.a(new d());
        this.f7134d = AbstractC0641b.a(new c(str));
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i2, i3);
        B0.i.d(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
        this.f7135e = mediaFormatCreateVideoFormat;
        this.f7132b = new b(f(), fileDescriptor, i6);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", i4);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", i5);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", f7130i);
        if (i7 != -1) {
            mediaFormatCreateVideoFormat.setInteger("profile", i7);
            mediaFormatCreateVideoFormat.setInteger("color-standard", 6);
            mediaFormatCreateVideoFormat.setInteger("color-range", 2);
            mediaFormatCreateVideoFormat.setInteger("color-transfer", h(i7));
        }
        if (f7129h) {
            Log.d(f7128g, "format: " + mediaFormatCreateVideoFormat);
        }
        f().configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaCodec f() {
        return (MediaCodec) this.f7134d.getValue();
    }

    private final Surface g() {
        return (Surface) this.f7133c.getValue();
    }

    private final int h(int i2) {
        if (i2 != 2) {
            return (i2 == 4096 || i2 == 8192) ? 6 : 3;
        }
        return 7;
    }

    public final void d() {
        b.a aVarC = this.f7132b.c();
        aVarC.sendMessage(aVarC.obtainMessage(b.a.f7146b.a()));
    }

    public final Surface e() {
        return g();
    }

    public final void i(boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putInt("drop-input-frames", z2 ? 1 : 0);
        f().setParameters(bundle);
    }

    public final void j(FileDescriptor fileDescriptor) {
        B0.i.e(fileDescriptor, "outputFile");
        this.f7132b.f();
        i(true);
        this.f7132b.d(fileDescriptor);
    }

    public final void k() throws InterruptedException {
        if (f7129h) {
            Log.d(f7128g, "releasing encoder objects");
        }
        b.a aVarC = this.f7132b.c();
        aVarC.sendMessage(aVarC.obtainMessage(b.a.f7146b.b()));
        try {
            this.f7132b.join();
        } catch (InterruptedException e2) {
            Log.w(f7128g, "Encoder thread join() was interrupted", e2);
        }
        f().stop();
        f().release();
    }

    public final void l() {
        i(true);
        f().start();
        this.f7132b.start();
        this.f7132b.g();
    }
}
