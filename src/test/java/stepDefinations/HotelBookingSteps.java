package stepDefinations;

import java.util.List;

import org.testng.Assert;

import baseclass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HotelBookingPage;
import utils.ReusableMethods;
 
public class HotelBookingSteps extends BaseClass{
	
	HotelBookingPage hbp ; 
	ReusableMethods rm;
@Given("Open HotelBooking Form on browser")
public void open_hotel_booking_form_on_browser() {

	setup();
   hbp = new HotelBookingPage(driver);
   rm = new ReusableMethods(driver);
}

@Given("User filled all the data")
public void user_filled_all_the_data() {
  
   hbp.enterLastName("pachare");
   hbp.enterPhoneNumber("9078563412");
   hbp.enterEmail("abc@gmail.com");
   hbp.selectRoomType("Double Room");
   hbp.enterGuestNum("2");
   hbp.enterDateCheckIn("23/07/2025");
   hbp.enterDateCheckOut("24/07/2025");
   hbp.clickFreePickup();
   hbp.selectGuestRating("Good");
   hbp.selectLocation("Gateway");
   hbp.enterMessage("The view is good");
   
}

@When("User should not enter the first name and click on submit")
public void user_should_not_enter_the_first_name_and_click_on_submit() {
	
	hbp.clickSubmit();
}



@Then("User should see error message that  firstname is required")
public void user_should_see_error_message_that_firstname_is_required() {
    String exp = "Please enter your name.";
    String res = hbp.getNameErrorMessage();
    
    Assert.assertEquals(exp, res);
    tearDown();
}

@Given("User filled all the data  except email")
public void user_filled_all_the_data_except_email() {

	   hbp.enterFirstName("Rahul");
	   hbp.enterLastName("pachare");
	   hbp.enterPhoneNumber("9078563412");
	   hbp.selectRoomType("Double Room");
	   hbp.enterGuestNum("2");
	   hbp.enterDateCheckIn("23/07/2025");
	   hbp.enterDateCheckOut("24/07/2025");
	   hbp.clickFreePickup();
	   hbp.selectGuestRating("Good");
	   hbp.selectLocation("Gateway");
	   hbp.enterMessage("The view is good");
}

@When("User click on submit")
public void user_click_on_submit() {
	hbp.clickSubmit();
}

@Then("User should see error message that  email is required")
public void user_should_see_error_message_that_email_is_required() {
	String exp = "Please enter your email.";
    String res = hbp.getEmailErrorMessage();
    if(!exp.equals(res)) {
    	rm.captureScreenShot("eamilError");
    }
    Assert.assertEquals(exp, res);
    tearDown();
}


@Given("The user fills all fields except Mobile Number")
public void the_user_fills_all_fields_except_mobile_number() {
	 hbp.enterFirstName("Rahul");
	   hbp.enterLastName("pachare");
	   hbp.enterEmail("abc@gmail.com");
	   hbp.selectRoomType("Double Room");
	   hbp.enterGuestNum("2");
	   hbp.enterDateCheckIn("23/07/2025");
	   hbp.enterDateCheckOut("24/07/2025");
	   hbp.clickFreePickup();
	   hbp.selectGuestRating("Good");
	   hbp.selectLocation("Gateway");
	   hbp.enterMessage("The view is good");
}


@Then("The user should see an error message {string}")
public void the_user_should_see_an_error_message(String string) {
	
    String res = hbp.getPhoneErrorMessage();
    
    Assert.assertEquals(string, res);
    tearDown();
}

@Given("User should be on the hotelbooking form")
public void user_should_be_on_the_hotelbooking_form() {
   
}
@When("User enters all details correctly")
public void user_enters_all_details_correctly(List<String> data) {
	hbp.enterFirstName(data.get(0));
	hbp.enterLastName(data.get(1));
	hbp.enterEmail(data.get(2));
	hbp.enterPhoneNumber(data.get(3));
	hbp.selectRoomType(data.get(4));
	hbp.enterGuestNum(data.get(5));
	hbp.enterDateCheckIn(data.get(6));
	hbp.enterDateCheckOut(data.get(7));
	if(data.get(8).equalsIgnoreCase("Yes")) {
		hbp.clickFreePickup();
	}
	hbp.selectGuestRating(data.get(9));
	hbp.selectLocation(data.get(10));
	
	hbp.enterMessage(data.get(11));
	
	hbp.clickSubmit();
	
	
}
@Then("User should see the details below")
public void user_should_see_the_details_below() {
   String text = "Your Details:";
   String res =hbp.getYourDetails();
   
   Assert.assertEquals(text, res);
   tearDown();
}


}
