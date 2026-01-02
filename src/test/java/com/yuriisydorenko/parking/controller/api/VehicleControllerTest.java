package com.yuriisydorenko.parking.controller.api;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import com.yuriisydorenko.parking.model.request.CheckInRequest;
import com.yuriisydorenko.parking.model.response.CheckInResponse;
import com.yuriisydorenko.parking.model.response.CheckOutResponse;
import com.yuriisydorenko.parking.service.parking.VehicleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@ExtendWith(MockitoExtension.class)
class VehicleControllerTest {

    private static final String PATH = "/api/vehicles";

    @Mock
    private VehicleService vehicleService;

    private MockMvc mockMvc;

    private final JsonMapper jsonMapper = new JsonMapper();

    @BeforeEach
    void init() {
        VehicleController vehicleController = new VehicleController(vehicleService);

        mockMvc = MockMvcBuilders.standaloneSetup(vehicleController)
                .setMessageConverters(new JacksonJsonHttpMessageConverter(jsonMapper))
                .build();
    }

    private static final String CHECK_IN_JSON_REQUEST = """
            {
                "lotId": 1,
                "licensePlate": "ABC-123",
                "vehicleType": "MOTORCYCLE",
                "feeType": "DEFAULT"
            }
            """;

    private static final String CHECK_IN_JSON_RESPONSE = """
            {
                "licensePlate": "ABC-123",
                "vehicleType": "MOTORCYCLE",
                "entryTimestamp": "2025-11-11T11:11:11Z",
                "levelNumber": 1,
                "slotNumber": "A1"
            }
            """;

    @Test
    void checkIn_shouldReturnSuccessResponse() throws Exception {
        when(vehicleService.checkIn(createCheckInRequest())).thenReturn(createCheckInResponse());

        MockHttpServletResponse response = mockMvc.perform(
                post(PATH)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(CHECK_IN_JSON_REQUEST)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEqualToIgnoringWhitespace(CHECK_IN_JSON_RESPONSE);
    }

    private CheckInRequest createCheckInRequest() {
        CheckInRequest request = new CheckInRequest();

        request.setLotId(1L);
        request.setLicensePlate("ABC-123");
        request.setVehicleType(VehicleType.MOTORCYCLE);
        request.setFeeType(FeeType.DEFAULT);

        return request;
    }

    private CheckInResponse createCheckInResponse() {
        return new CheckInResponse(
                "ABC-123",
                VehicleType.MOTORCYCLE,
                Instant.parse("2025-11-11T11:11:11Z"),
                1,
                "A1"
        );
    }

    private static final String ACTIVE_CHECK_INS_JSON_RESPONSE = """
            [
                {
                    "licensePlate": "ABC-123",
                    "vehicleType": "MOTORCYCLE",
                    "entryTimestamp": "2025-11-11T11:11:11Z",
                    "levelNumber": 1,
                    "slotNumber": "A1"
                },
                {
                    "licensePlate": "QWE-456",
                    "vehicleType": "TRUCK",
                    "entryTimestamp": "2025-12-12T12:12:12Z",
                    "levelNumber": 2,
                    "slotNumber": "A2"
                }
            ]
            """;

    @Test
    void getActiveCheckIns_shouldReturnSuccessResponse() throws Exception {
        when(vehicleService.getActiveCheckIns()).thenReturn(createCheckInsResponse());

        MockHttpServletResponse response = mockMvc.perform(
                get(PATH).accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEqualToIgnoringWhitespace(ACTIVE_CHECK_INS_JSON_RESPONSE);
    }

    private List<CheckInResponse> createCheckInsResponse() {
        CheckInResponse checkIn1 = new CheckInResponse(
                "ABC-123",
                VehicleType.MOTORCYCLE,
                Instant.parse("2025-11-11T11:11:11Z"),
                1,
                "A1"
        );

        CheckInResponse checkIn2 = new CheckInResponse(
                "QWE-456",
                VehicleType.TRUCK,
                Instant.parse("2025-12-12T12:12:12Z"),
                2,
                "A2"
        );

        return List.of(checkIn1, checkIn2);
    }

    private static final String CHECK_OUT_JSON_RESPONSE = """
            {
                "entryTimestamp": "2025-11-11T11:11:11Z",
                "exitTimestamp": "2025-11-11T11:11:24Z",
                "totalDuration": "13:25:24",
                "fee": 21.57
            }
            """;

    @Test
    void checkOut_shouldReturnSuccessResponse() throws Exception {
        when(vehicleService.checkOut("ABC-123")).thenReturn(createCheckOutResponse());

        MockHttpServletResponse response = mockMvc.perform(
                delete(PATH + "/ABC-123").accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEqualToIgnoringWhitespace(CHECK_OUT_JSON_RESPONSE);
    }

    private CheckOutResponse createCheckOutResponse() {
        return new CheckOutResponse(
                Instant.parse("2025-11-11T11:11:11Z"),
                Instant.parse("2025-11-11T11:11:24Z"),
                "13:25:24",
                BigDecimal.valueOf(21.57)
        );
    }


}