package in.gov.vocport.dto;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@SqlResultSetMapping(
        name = "vesselNumberEirDto",
        classes = @ConstructorResult(
                targetClass = VesselNumberEirDto.class,
                columns = {
                        @ColumnResult(name = "vessel_no",type = String.class),
                        @ColumnResult(name = "vessel_name", type = String.class)
                }
        )
)
public class VesselNumberEirDto {
    @Id
    private String vesselNo;
    private String vesselName;
}
