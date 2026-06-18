package com.sglenterprise.backend.config;

import com.sglenterprise.backend.entity.ProjectCategory;
import com.sglenterprise.backend.entity.ProjectPortfolio;
import com.sglenterprise.backend.entity.ServiceItem;
import com.sglenterprise.backend.repository.ProjectPortfolioRepository;
import com.sglenterprise.backend.repository.ServiceItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(2) // Runs after AdminUserSeeder
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final ServiceItemRepository serviceRepository;
    private final ProjectPortfolioRepository projectRepository;

    @Override
    public void run(String... args) {
        seedServices();
        seedProjects();
    }

    private void seedServices() {
        if (serviceRepository.count() == 0) {
            List<ServiceItem> services = List.of(
                    ServiceItem.builder()
                            .title("Rooftop Solar Systems")
                            .description("Turn your rooftop into a power plant with engineered residential & commercial rooftop arrays.")
                            .iconName("Home")
                            .build(),
                    ServiceItem.builder()
                            .title("On-Grid Solar Systems")
                            .description("Net-metered grid-tied systems that slash bills and feed surplus power back to the DISCOM.")
                            .iconName("Plug")
                            .build(),
                    ServiceItem.builder()
                            .title("Off-Grid Solar Systems")
                            .description("Battery-backed standalone systems for villages, farms and remote sites with no grid.")
                            .iconName("BatteryCharging")
                            .build(),
                    ServiceItem.builder()
                            .title("Hybrid Solar Solutions")
                            .description("Best of both worlds — grid-tied savings with battery backup for uninterrupted power.")
                            .iconName("Layers")
                            .build(),
                    ServiceItem.builder()
                            .title("Solar Water Pumps")
                            .description("DC/AC solar pumps for irrigation, drinking water and livestock under PM-KUSUM compliance.")
                            .iconName("Droplets")
                            .build(),
                    ServiceItem.builder()
                            .title("Solar Street Lights")
                            .description("All-in-one LED solar street lights for villages, panchayats, campuses and highways.")
                            .iconName("Lightbulb")
                            .build(),
                    ServiceItem.builder()
                            .title("Solar Inverters & Batteries")
                            .description("Authorised dealer for ABB, Luminous, Microtek, UTL and tubular Li-ion battery banks.")
                            .iconName("Cpu")
                            .build(),
                    ServiceItem.builder()
                            .title("Solar Maintenance (AMC)")
                            .description("Annual maintenance, panel cleaning, inverter diagnostics and 24×7 service support.")
                            .iconName("Wrench")
                            .build()
            );

            serviceRepository.saveAll(services);
            log.info("Successfully seeded {} solar services catalog.", services.size());
        }
    }

    private void seedProjects() {
        if (projectRepository.count() == 0) {
            List<ProjectPortfolio> projects = List.of(
                    ProjectPortfolio.builder()
                            .title("Rooftop Solar Water Heater")
                            .category(ProjectCategory.RESIDENTIAL)
                            .location("Bhubaneswar")
                            .capacity("200 LPD")
                            .imageUrl("https://images.unsplash.com/photo-1613665813446-82a78c468a1d?w=800&auto=format&fit=crop&q=80")
                            .description("Hybrid flat-plate + ETC system installed for a 4-BHK villa with year-round hot water.")
                            .build(),
                    ProjectPortfolio.builder()
                            .title("On-Grid Rooftop Plant")
                            .category(ProjectCategory.COMMERCIAL)
                            .location("Cuttack")
                            .capacity("25 kWp")
                            .imageUrl("https://images.unsplash.com/photo-1509391366360-2e959784a276?w=800&auto=format&fit=crop&q=80")
                            .description("Net-metered grid-tie installation cutting monthly bills by 92% for a retail showroom.")
                            .build(),
                    ProjectPortfolio.builder()
                            .title("Industrial ABB Inverter Plant")
                            .category(ProjectCategory.INDUSTRIAL)
                            .location("Khordha")
                            .capacity("50 kW")
                            .imageUrl("https://images.unsplash.com/photo-1508514177221-188b1cf16e9d?w=800&auto=format&fit=crop&q=80")
                            .description("ABB string-inverter based three-phase plant commissioned for an MSME unit.")
                            .build(),
                    ProjectPortfolio.builder()
                            .title("Solar Water Pump")
                            .category(ProjectCategory.AGRICULTURAL)
                            .location("Mayurbhanj")
                            .capacity("5 HP")
                            .imageUrl("https://images.unsplash.com/photo-1595246140625-573b715d11dc?w=800&auto=format&fit=crop&q=80")
                            .description("Off-grid solar pump irrigating 4 acres of vegetable cultivation under KUSUM scheme.")
                            .build(),
                    ProjectPortfolio.builder()
                            .title("Elevated Water Tank Solar Pump")
                            .category(ProjectCategory.COMMUNITY)
                            .location("Keonjhar")
                            .capacity("3 HP")
                            .imageUrl("https://images.unsplash.com/photo-1581092160607-ee22621dd758?w=800&auto=format&fit=crop&q=80")
                            .description("Solar-powered overhead water tank serving a tribal hamlet with safe drinking water.")
                            .build(),
                    ProjectPortfolio.builder()
                            .title("ETC Solar Water Heater")
                            .category(ProjectCategory.RESIDENTIAL)
                            .location("Bhubaneswar")
                            .capacity("150 LPD")
                            .imageUrl("https://images.unsplash.com/photo-1548613053-220efc6202f9?w=800&auto=format&fit=crop&q=80")
                            .description("Evacuated tube collector hot water system for a multi-family residence.")
                            .build()
            );

            projectRepository.saveAll(projects);
            log.info("Successfully seeded {} solar project showcases.", projects.size());
        }
    }
}
