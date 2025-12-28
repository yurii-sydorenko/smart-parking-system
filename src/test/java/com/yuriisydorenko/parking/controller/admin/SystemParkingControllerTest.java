package com.yuriisydorenko.parking.controller.admin;

import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.model.constant.ParkingSlotType;
import com.yuriisydorenko.parking.model.dto.ParkingLevel;
import com.yuriisydorenko.parking.model.dto.ParkingSlot;
import com.yuriisydorenko.parking.model.request.CreateParkingLevelRequest;
import com.yuriisydorenko.parking.model.request.CreateParkingLotRequest;
import com.yuriisydorenko.parking.model.request.CreateParkingSlotRequest;
import com.yuriisydorenko.parking.model.request.UpdateParkingSlotRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingLevelResponse;
import com.yuriisydorenko.parking.model.response.CreateParkingLotResponse;
import com.yuriisydorenko.parking.model.response.CreateParkingSlotResponse;
import com.yuriisydorenko.parking.service.parking.ParkingLevelService;
import com.yuriisydorenko.parking.service.parking.ParkingLotService;
import com.yuriisydorenko.parking.service.parking.ParkingSlotService;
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

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@ExtendWith(MockitoExtension.class)
class SystemParkingControllerTest {

    private static final String PATH = "/api/system";

    @Mock
    private ParkingLotService parkingLotService;
    @Mock
    private ParkingLevelService parkingLevelService;
    @Mock
    private ParkingSlotService parkingSlotService;

    private MockMvc mockMvc;

    private final JsonMapper jsonMapper = new JsonMapper();

    @BeforeEach
    void init() {
        SystemParkingController systemParkingController = new SystemParkingController(parkingLotService, parkingLevelService, parkingSlotService);

        mockMvc = MockMvcBuilders.standaloneSetup(systemParkingController)
                .setMessageConverters(new JacksonJsonHttpMessageConverter(jsonMapper))
                .build();
    }

    private static final String CREATE_LOT_JSON_REQUEST = """
            {
              "name": "Test Lot",
              "levels": [
                {
                  "number": 1,
                  "slots": [
                     {
                        "number": "A1",
                        "parkingSlotType": "COMPACT"
                     }
                  ]
                }
              ]
            }
            """;

    private static final String CREATE_LOT_JSON_RESPONSE = """
            {
              "lotId": 1
            }
            """;

    @Test
    void createParkingLot_shouldReturnSuccessResponse() throws Exception {
        when(parkingLotService.createParkingLot(createParkingLotRequest()))
                .thenReturn(new CreateParkingLotResponse(1L));

        MockHttpServletResponse response = mockMvc.perform(
                post(PATH + "/parking-lots")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(CREATE_LOT_JSON_REQUEST)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEqualToIgnoringWhitespace(CREATE_LOT_JSON_RESPONSE);
    }

    private CreateParkingLotRequest createParkingLotRequest() {
        CreateParkingLotRequest request = new CreateParkingLotRequest();
        request.setName("Test Lot");

        ParkingLevel level = new ParkingLevel();
        level.setNumber(1);

        ParkingSlot slot = new ParkingSlot();
        slot.setNumber("A1");
        slot.setParkingSlotType(ParkingSlotType.COMPACT);

        level.setSlots(List.of(slot));
        request.setLevels(List.of(level));

        return request;
    }

    @Test
    void deleteParkingLot_shouldReturnSuccessResponse() throws Exception {
        MockHttpServletResponse response = mockMvc.perform(
                delete(PATH + "/parking-lots/1").accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEmpty();

        verify(parkingLotService).deleteParkingLot(1L);
    }

    private static final String CREATE_LEVEL_JSON_REQUEST = """
            {
              "lotId": 1,
              "level": {
                "number": 2,
                "slots": [
                  {
                    "number": "B1",
                    "parkingSlotType": "LARGE"
                  }
                ]
              }
            }
            """;

    private static final String CREATE_LEVEL_JSON_RESPONSE = """
            {
              "levelId": 2
            }
            """;

    @Test
    void createParkingLevel_shouldReturnSuccessResponse() throws Exception {
        when(parkingLevelService.createParkingLevel(createParkingLevelRequest()))
                .thenReturn(new CreateParkingLevelResponse(2L));

        MockHttpServletResponse response = mockMvc.perform(
                post(PATH + "/parking-levels")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(CREATE_LEVEL_JSON_REQUEST)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEqualToIgnoringWhitespace(CREATE_LEVEL_JSON_RESPONSE);
    }

    private CreateParkingLevelRequest createParkingLevelRequest() {
        CreateParkingLevelRequest request = new CreateParkingLevelRequest();

        request.setLotId(1L);

        ParkingLevel level = new ParkingLevel();
        level.setNumber(2);

        ParkingSlot slot = new ParkingSlot();
        slot.setNumber("B1");
        slot.setParkingSlotType(ParkingSlotType.LARGE);

        level.setSlots(List.of(slot));
        request.setLevel(level);

        return request;
    }

    @Test
    void deleteParkingLevel_shouldReturnSuccessResponse() throws Exception {
        MockHttpServletResponse response = mockMvc.perform(
                delete(PATH + "/parking-levels/2").accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEmpty();

        verify(parkingLevelService).deleteParkingLevel(2L);
    }

    private static final String CREATE_SLOT_JSON_REQUEST = """
            {
              "levelId": 2,
              "slot": {
                "number": "C1",
                "parkingSlotType": "MOTORCYCLE"
              }
            }
            """;

    private static final String CREATE_SLOT_JSON_RESPONSE = """
            {
              "slotId": 3
            }
            """;

    @Test
    void createParkingSlot_shouldReturnSuccessResponse() throws Exception {
        when(parkingSlotService.createParkingSlot(createParkingSlotRequest()))
                .thenReturn(new CreateParkingSlotResponse(3L));

        MockHttpServletResponse response = mockMvc.perform(
                post(PATH + "/parking-slots")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(CREATE_SLOT_JSON_REQUEST)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEqualToIgnoringWhitespace(CREATE_SLOT_JSON_RESPONSE);
    }

    private CreateParkingSlotRequest createParkingSlotRequest() {
        CreateParkingSlotRequest request = new CreateParkingSlotRequest();

        request.setLevelId(2L);

        ParkingSlot parkingSlot = new ParkingSlot();
        parkingSlot.setNumber("C1");
        parkingSlot.setParkingSlotType(ParkingSlotType.MOTORCYCLE);
        request.setSlot(parkingSlot);

        return request;
    }

    @Test
    void updateParkingSlot_shouldReturnSuccessResponse() throws Exception {
        String updateJson = """
                {
                  "status": "UNDER_MAINTENANCE"
                }
                """;

        MockHttpServletResponse response = mockMvc.perform(
                patch(PATH + "/parking-slots/3")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateJson)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEmpty();

        verify(parkingSlotService).updateParkingSlot(3L, new UpdateParkingSlotRequest(ParkingSlotStatus.UNDER_MAINTENANCE));
    }

    @Test
    void deleteParkingSlot_shouldReturnSuccessResponse() throws Exception {
        MockHttpServletResponse response = mockMvc.perform(
                delete(PATH + "/parking-slots/3").accept(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        assertThat(response.getContentAsString()).isEmpty();

        verify(parkingSlotService).deleteParkingSlot(3L);
    }

}
