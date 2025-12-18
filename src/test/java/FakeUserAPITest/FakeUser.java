package FakeUserAPITest;


import com.fasterxml.jackson.annotation.JsonProperty;

import FakeUserAPITest.FakeUser.Addresses.Geolocation.GeolocationBuilder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FakeUser {
	private String email;
	private String username;
	private String password;
	private String phoneno;
	private Name name;
	private Addresses address;
		
	
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Builder
	public static class Name {
		private String firstname;
		private String lastname;
	}
	
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Builder
	public static class Addresses {
		private String city;
		private String Street;
		private String number;
		private String zipcode;
		private Geolocation geolocation;
	
		@Data
		@AllArgsConstructor
		@NoArgsConstructor
		@Builder
		public static class Geolocation{
			private String lat;
			@JsonProperty("long")
			private String longitude;
		}
		
		
	}
	
}
