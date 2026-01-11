package androidx.media;

import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f3316a = aVar.p(audioAttributesImplBase.f3316a, 1);
        audioAttributesImplBase.f3317b = aVar.p(audioAttributesImplBase.f3317b, 2);
        audioAttributesImplBase.f3318c = aVar.p(audioAttributesImplBase.f3318c, 3);
        audioAttributesImplBase.f3319d = aVar.p(audioAttributesImplBase.f3319d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f3316a, 1);
        aVar.F(audioAttributesImplBase.f3317b, 2);
        aVar.F(audioAttributesImplBase.f3318c, 3);
        aVar.F(audioAttributesImplBase.f3319d, 4);
    }
}
