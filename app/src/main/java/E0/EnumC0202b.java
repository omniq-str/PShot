package e0;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: e0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class EnumC0202b implements InterfaceC0203c {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0202b f4733a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0202b f4734b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0202b f4735c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0202b f4736d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0202b f4737e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC0202b f4738f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC0202b f4739g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumC0202b[] f4740h;

    /* renamed from: e0.b$a */
    enum a extends EnumC0202b {
        a(String str, int i2) {
            super(str, i2, null);
        }

        @Override // e0.InterfaceC0203c
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f4733a = aVar;
        EnumC0202b enumC0202b = new EnumC0202b("UPPER_CAMEL_CASE", 1) { // from class: e0.b.b
            {
                a aVar2 = null;
            }

            @Override // e0.InterfaceC0203c
            public String a(Field field) {
                return EnumC0202b.e(field.getName());
            }
        };
        f4734b = enumC0202b;
        EnumC0202b enumC0202b2 = new EnumC0202b("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: e0.b.c
            {
                a aVar2 = null;
            }

            @Override // e0.InterfaceC0203c
            public String a(Field field) {
                return EnumC0202b.e(EnumC0202b.d(field.getName(), ' '));
            }
        };
        f4735c = enumC0202b2;
        EnumC0202b enumC0202b3 = new EnumC0202b("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: e0.b.d
            {
                a aVar2 = null;
            }

            @Override // e0.InterfaceC0203c
            public String a(Field field) {
                return EnumC0202b.d(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f4736d = enumC0202b3;
        EnumC0202b enumC0202b4 = new EnumC0202b("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: e0.b.e
            {
                a aVar2 = null;
            }

            @Override // e0.InterfaceC0203c
            public String a(Field field) {
                return EnumC0202b.d(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f4737e = enumC0202b4;
        EnumC0202b enumC0202b5 = new EnumC0202b("LOWER_CASE_WITH_DASHES", 5) { // from class: e0.b.f
            {
                a aVar2 = null;
            }

            @Override // e0.InterfaceC0203c
            public String a(Field field) {
                return EnumC0202b.d(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f4738f = enumC0202b5;
        EnumC0202b enumC0202b6 = new EnumC0202b("LOWER_CASE_WITH_DOTS", 6) { // from class: e0.b.g
            {
                a aVar2 = null;
            }

            @Override // e0.InterfaceC0203c
            public String a(Field field) {
                return EnumC0202b.d(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        f4739g = enumC0202b6;
        f4740h = new EnumC0202b[]{aVar, enumC0202b, enumC0202b2, enumC0202b3, enumC0202b4, enumC0202b5, enumC0202b6};
    }

    private EnumC0202b(String str, int i2) {
    }

    static String d(String str, char c2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    static String e(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    return str;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i2 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i2) + upperCase + str.substring(i2 + 1);
            }
        }
        return str;
    }

    public static EnumC0202b valueOf(String str) {
        return (EnumC0202b) Enum.valueOf(EnumC0202b.class, str);
    }

    public static EnumC0202b[] values() {
        return (EnumC0202b[]) f4740h.clone();
    }

    /* synthetic */ EnumC0202b(String str, int i2, a aVar) {
        this(str, i2);
    }
}
