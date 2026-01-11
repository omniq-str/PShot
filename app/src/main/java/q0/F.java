package q0;

import android.content.Context;
import android.media.SoundPool;
import com.riseupgames.proshot2.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public class F {

    /* renamed from: a, reason: collision with root package name */
    private SoundPool f6893a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap f6894b = new HashMap();

    public F(Context context) {
        this.f6893a = null;
        this.f6893a = new SoundPool(4, 3, 0);
        this.f6894b.put(Integer.valueOf(R.raw.countdownbeeplow), Integer.valueOf(this.f6893a.load(context, R.raw.countdownbeeplow, 1)));
        this.f6894b.put(Integer.valueOf(R.raw.countdownbeephigh), Integer.valueOf(this.f6893a.load(context, R.raw.countdownbeephigh, 1)));
        this.f6894b.put(Integer.valueOf(R.raw.camera_shutter_up1), Integer.valueOf(this.f6893a.load(context, R.raw.camera_shutter_up1, 1)));
    }

    public void a(int i2) {
        this.f6893a.play(((Integer) this.f6894b.get(Integer.valueOf(i2))).intValue(), 0.99f, 0.99f, 0, 0, 1.0f);
    }

    public void b() {
        SoundPool soundPool = this.f6893a;
        if (soundPool != null) {
            soundPool.release();
            this.f6893a = null;
        }
    }
}
