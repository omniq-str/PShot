package q0;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.util.Iterator;
import r.AbstractC0588a;

/* renamed from: q0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0564a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6992a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f6993b;

    /* renamed from: d, reason: collision with root package name */
    private BluetoothHeadset f6995d;

    /* renamed from: g, reason: collision with root package name */
    private c f6998g;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6996e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6997f = false;

    /* renamed from: h, reason: collision with root package name */
    private final BluetoothProfile.ServiceListener f6999h = new C0060a();

    /* renamed from: i, reason: collision with root package name */
    private final BroadcastReceiver f7000i = new b();

    /* renamed from: c, reason: collision with root package name */
    private BluetoothAdapter f6994c = BluetoothAdapter.getDefaultAdapter();

    /* renamed from: q0.a$a, reason: collision with other inner class name */
    class C0060a implements BluetoothProfile.ServiceListener {
        C0060a() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i2, BluetoothProfile bluetoothProfile) {
            if (i2 == 1) {
                C0564a.this.f6995d = (BluetoothHeadset) bluetoothProfile;
                C0564a.this.e();
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i2) {
            if (i2 == 1) {
                C0564a.this.f6995d = null;
            }
        }
    }

    /* renamed from: q0.a$b */
    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!"android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
                if ("android.media.ACTION_SCO_AUDIO_STATE_UPDATED".equals(action)) {
                    intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                    return;
                }
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
            if (intExtra == 2) {
                C0564a.this.e();
            } else if (intExtra == 0) {
                C0564a.this.l();
                if (C0564a.this.f6998g != null) {
                    C0564a.this.f6998g.r();
                }
            }
        }
    }

    /* renamed from: q0.a$c */
    public interface c {
        void r();

        void y();
    }

    public C0564a(Context context, c cVar) {
        this.f6992a = context;
        this.f6998g = cVar;
        this.f6993b = (AudioManager) context.getSystemService("audio");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f6995d != null && f(this.f6992a)) {
            Iterator<BluetoothDevice> it = this.f6995d.getConnectedDevices().iterator();
            while (it.hasNext()) {
                if (this.f6995d.getConnectionState(it.next()) == 2) {
                    c cVar = this.f6998g;
                    if (cVar != null) {
                        cVar.y();
                    }
                    j();
                    return;
                }
            }
        }
    }

    public static boolean f(Context context) {
        return AbstractC0588a.a(context, "android.permission.RECORD_AUDIO") == 0 && AbstractC0588a.a(context, "android.permission.MODIFY_AUDIO_SETTINGS") == 0 && AbstractC0588a.a(context, "android.permission.BLUETOOTH_CONNECT") == 0;
    }

    private void h() {
        if (this.f6997f) {
            return;
        }
        this.f6997f = true;
        this.f6994c.getProfileProxy(this.f6992a, this.f6999h, 1);
    }

    private void j() {
        if (this.f6996e || !this.f6993b.isBluetoothScoAvailableOffCall()) {
            return;
        }
        this.f6993b.setMode(3);
        this.f6993b.startBluetoothSco();
        this.f6993b.setBluetoothScoOn(true);
        this.f6996e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.f6996e) {
            this.f6993b.setBluetoothScoOn(false);
            this.f6993b.stopBluetoothSco();
            this.f6993b.setMode(0);
            this.f6996e = false;
        }
    }

    public void g() {
        this.f6997f = false;
        h();
    }

    public void i() {
        BluetoothAdapter bluetoothAdapter = this.f6994c;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        this.f6992a.registerReceiver(this.f7000i, intentFilter);
        h();
    }

    public void k() {
        try {
            this.f6992a.unregisterReceiver(this.f7000i);
        } catch (Exception unused) {
        }
        BluetoothHeadset bluetoothHeadset = this.f6995d;
        if (bluetoothHeadset != null) {
            this.f6994c.closeProfileProxy(1, bluetoothHeadset);
            this.f6995d = null;
        }
        l();
        this.f6997f = false;
    }
}
