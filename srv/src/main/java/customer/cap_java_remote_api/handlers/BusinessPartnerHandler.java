package customer.cap_java_remote_api.handlers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sap.cds.Result;
import com.sap.cds.services.cds.CdsReadEventContext;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.On;
import com.sap.cds.services.handler.annotations.ServiceName;

import cds.gen.api_business_partner.ApiBusinessPartner;
import cds.gen.businesspartnerservice.BusinessPartner_;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
@ServiceName("BusinessPartnerService")
public class BusinessPartnerHandler implements EventHandler {

    @Autowired
    ApiBusinessPartner remoteBp;

    private static final Logger logger = LoggerFactory.getLogger(BusinessPartnerHandler.class);
    @On(entity = BusinessPartner_.CDS_NAME )
    public Result readBusinessPartner(CdsReadEventContext context) {
        try {
            logger.info("Reading Business Partner data from S/4HANA with CQN: {}", context.getCqn());
            return remoteBp.run(context.getCqn());
        } catch (Exception e) {
            logger.error("Error while reading Business Partner data from S/4HANA.", e);
            throw new RuntimeException(e);
        }
    }
}