package q0;

import android.media.AudioRecord;
import n0.C0286o;

/* loaded from: classes.dex */
public class E {

    /* renamed from: b, reason: collision with root package name */
    private int f6891b;

    /* renamed from: a, reason: collision with root package name */
    private AudioRecord f6890a = null;

    /* renamed from: c, reason: collision with root package name */
    short[] f6892c = new short[1];

    public double a() {
        AudioRecord audioRecord = this.f6890a;
        if (audioRecord == null) {
            return 0.0d;
        }
        audioRecord.read(this.f6892c, 0, this.f6891b);
        int iAbs = 0;
        for (short s2 : this.f6892c) {
            if (Math.abs((int) s2) > iAbs) {
                iAbs = Math.abs((int) s2);
            }
        }
        return iAbs;
    }

    public void b(int i2) throws IllegalStateException {
        try {
            this.f6891b = AudioRecord.getMinBufferSize(C0286o.f5642m.e("MIC_KHZ"), 12, 2);
            AudioRecord audioRecord = new AudioRecord(i2, C0286o.f5642m.e("MIC_KHZ"), 12, 2, this.f6891b);
            this.f6890a = audioRecord;
            if (audioRecord.getState() != 1) {
                this.f6891b = AudioRecord.getMinBufferSize(C0286o.f5642m.e("MIC_KHZ"), 16, 2);
                this.f6890a = new AudioRecord(i2, C0286o.f5642m.e("MIC_KHZ"), 16, 2, this.f6891b);
            }
        } catch (IllegalStateException unused) {
            this.f6891b = AudioRecord.getMinBufferSize(C0286o.f5642m.e("MIC_KHZ"), 16, 2);
            this.f6890a = new AudioRecord(i2, C0286o.f5642m.e("MIC_KHZ"), 16, 2, this.f6891b);
        }
        if (this.f6890a.getState() == 1) {
            this.f6890a.startRecording();
            this.f6892c = new short[this.f6891b];
        }
    }

    public void c() throws IllegalStateException {
        AudioRecord audioRecord = this.f6890a;
        if (audioRecord != null) {
            audioRecord.stop();
            this.f6890a.release();
        }
        this.f6890a = null;
    }
}
