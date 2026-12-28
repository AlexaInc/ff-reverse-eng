package Z1;

import G7.n;
import android.os.Bundle;
import com.appsflyer.AdRevenueScheme;
import com.facebook.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2235w;
import org.json.JSONArray;
import s7.i;
import s7.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    private static boolean f3664b;

    /* renamed from: d, reason: collision with root package name */
    private static HashSet f3666d;

    /* renamed from: a, reason: collision with root package name */
    public static final c f3663a = new c();

    /* renamed from: c, reason: collision with root package name */
    private static final i f3665c = j.a(a.f3667b);

    static final class a extends n implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final a f3667b = new a();

        a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final HashSet invoke() {
            return L.f(new String[]{"_currency", "_valueToSum", "fb_availability", "fb_body_style", "fb_checkin_date", "fb_checkout_date", "fb_city", "fb_condition_of_vehicle", "fb_content_category", "fb_content_ids", "fb_content_name", "fb_content_type", "fb_contents", "fb_country", "fb_currency", "fb_delivery_category", "fb_departing_arrival_date", "fb_departing_departure_date", "fb_destination_airport", "fb_destination_ids", "fb_dma_code", "fb_drivetrain", "fb_exterior_color", "fb_fuel_type", "fb_hotel_score", "fb_interior_color", "fb_lease_end_date", "fb_lease_start_date", "fb_listing_type", "fb_make", "fb_mileage.unit", "fb_mileage.value", "fb_model", "fb_neighborhood", "fb_num_adults", "fb_num_children", "fb_num_infants", "fb_num_items", "fb_order_id", "fb_origin_airport", "fb_postal_code", "fb_predicted_ltv", "fb_preferred_baths_range", "fb_preferred_beds_range", "fb_preferred_neighborhoods", "fb_preferred_num_stops", "fb_preferred_price_range", "fb_preferred_star_ratings", "fb_price", "fb_property_type", "fb_region", "fb_returning_arrival_date", "fb_returning_departure_date", "fb_search_string", "fb_state_of_vehicle", "fb_status", "fb_suggested_destinations", "fb_suggested_home_listings", "fb_suggested_hotels", "fb_suggested_jobs", "fb_suggested_local_service_businesses", "fb_suggested_location_based_items", "fb_suggested_vehicles", "fb_transmission", "fb_travel_class", "fb_travel_end", "fb_travel_start", "fb_trim", "fb_user_bucket", "fb_value", "fb_vin", "fb_year", "lead_event_source", "predicted_ltv", "product_catalog_id", "app_user_id", "appVersion", "_eventName", "_eventName_md5", "_implicitlyLogged", "_inBackground", "_isTimedEvent", "_logTime", "_session_id", "_ui", "_valueToUpdate", "_is_fb_codeless", "_is_suggested_event", "_fb_pixel_referral_id", "fb_pixel_id", "trace_id", "subscription_id", "event_id", "_restrictedParams", "_onDeviceParams", "purchase_valid_result_type", "core_lib_included", "login_lib_included", "share_lib_included", "place_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "_codeless_action", "sdk_initialized", "billing_client_lib_included", "billing_service_lib_included", "user_data_keys", "device_push_token", "fb_mobile_pckg_fp", "fb_mobile_app_cert_hash", "aggregate_id", "anonymous_id", "campaign_ids", "fb_post_attachment", "receipt_data", AdRevenueScheme.AD_TYPE, "fb_content", "fb_content_id", "fb_description", "fb_level", "fb_max_rating_value", "fb_payment_info_available", "fb_registration_method", "fb_success", "pm", "_audiencePropertyIds", "cs_maca"});
        }
    }

    private c() {
    }

    private final HashSet a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            String string = jSONArray.getString(i5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final void b() {
        f3664b = true;
        f3663a.d();
    }

    private final void d() {
        C2235w o5 = C2200A.o(e.m(), false);
        if (o5 == null) {
            return;
        }
        HashSet a5 = a(o5.h());
        if (a5 == null) {
            a5 = c();
        }
        f3666d = a5;
    }

    public static final void e(Bundle bundle) {
        if (!f3664b || bundle == null || bundle.isEmpty() || f3666d == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Set<String> keySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "keySet(...)");
        for (String str : keySet) {
            HashSet hashSet = f3666d;
            Intrinsics.c(hashSet);
            if (!hashSet.contains(str)) {
                Intrinsics.c(str);
                arrayList.add(str);
            }
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            bundle.remove((String) obj);
        }
        bundle.putString("pm", "1");
    }

    public final HashSet c() {
        return (HashSet) f3665c.getValue();
    }
}
