package com.example.annadaan.Retrofitinstance;

import com.example.annadaan.ApiResponse.AcceptedFoodDataArray;
import com.example.annadaan.ApiResponse.AcceptedFoodModel;
import com.example.annadaan.ApiResponse.AcceptedFoodNgoResponse;
import com.example.annadaan.ApiResponse.CommonResponse;
import com.example.annadaan.ApiResponse.VendorProfileModel;
import com.example.annadaan.ApiResponse.VendorProfileResponse;
import com.example.annadaan.ApiResponse.ngoresponse;
import com.example.annadaan.ApiResponse.siginngoresponse;
import com.example.annadaan.ApiResponse.siginresponse;
import com.example.annadaan.ApiResponse.vendorallisting;
import com.example.annadaan.ApiResponse.vendorfoodpush;
import com.example.annadaan.ApiResponse.vendorpostresponse;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface Apiinterface {

    @FormUrlEncoded
    @POST("pushvendordetails.php")
    Call<vendorpostresponse> postvendordata(
            @Field("name") String name,
            @Field("email") String email,
            @Field("phone") String phone,
            @Field("password") String password,
            @Field("account_type") String account_type,
            @Field("address") String address,
            @Field("business_name") String business_name,
            @Field("business_description") String business_description,
            @Field("website_url") String website_url,
            @Field("average_daily_food") String average_daily_food,
            @Field("image1") String image1,
            @Field("image2") String image2,
            @Field("image3") String image3,
            @Field("image4") String image4
    );

   @FormUrlEncoded
    @POST("pushngodetails.php")
    Call<vendorpostresponse> postngodata(
            @Field("name") String name,
            @Field("email") String email,
            @Field("phonenumber") String phone,
            @Field("password") String password,
            @Field("address") String address,
            @Field("organizationname") String organizationname,
            @Field("organizationdescription") String organizationdescription,
            @Field("Registration_number") String Registration_number,
            @Field("capacity") String capacity,
            @Field("serviceArea") String serviceArea,
            @Field("Area_of_operation") String Area_of_operation,
            @Field("Ngo_certificate") String Ngo_certificate,
            @Field("Identity_proof") String Identity_proof,
            @Field("Address_proof") String Address_proof,
            @Field("Tax_certificate") String Tax_certificate,
            @Field("account_type") String account_type
    );
    @FormUrlEncoded
    @POST("Signinngo.php")
    Call<siginngoresponse> Ngosignin(@Field("email")String email, @Field("password")String password);

    @FormUrlEncoded
    @POST("Signinvendor.php")
    Call<siginresponse> Vendorsignin(@Field("email")String email,@Field("password")String password);

    @FormUrlEncoded

    @POST("vendorfoodpush.php")
    Call<vendorfoodpush> Vendorfoodpush( @Field("vendor_id") int vendorId,
                                         @Field("food_name") String foodName,
                                         @Field("phone_number") String phoneNumber,
                                         @Field("quantity") String quantity,
                                         @Field("food_image") String foodImage,
                                         @Field("expiry_datetime") String expiryDateTime,
                                         @Field("pickup_address") String pickupAddress);

    @FormUrlEncoded
    @POST("vendorallsharing.php")
    Call<vendorallisting> getVendorFoodList(
            @Field("vendor_id") int vendorId
    );

    @GET("ngo_home_fragment.php")
    Call<vendorallisting> getPendingFood();

    @GET("vendor_home_fragment.php")

    Call<AcceptedFoodDataArray> getAcceptedfood();

    @FormUrlEncoded
    @POST("update_food_status.php")
    Call<CommonResponse> updatestatus(@Field("food_id")int food_id, @Field("status")String status);

    @FormUrlEncoded
    @POST("ngo_accepted_food.php")
    Call<CommonResponse> ngoacceptedfood(@Field("food_id")int food_id,@Field("ngo_id")int ngo_id);

    @FormUrlEncoded
    @POST("vendorprofile.php")
    Call<VendorProfileModel> getVendorDashboard(
            @Field("vendor_id") int vendorId
    );
    @FormUrlEncoded
    @POST("ngoprofile.php")
    Call<ngoresponse> getngoDashboard(
            @Field("ngo_id") int ngoId
    );

@FormUrlEncoded
@POST("ngoallaccepted.php")
    Call<AcceptedFoodNgoResponse> getNgoAcceptedFood(
            @Field("ngo_id") int ngoId
    );

}
