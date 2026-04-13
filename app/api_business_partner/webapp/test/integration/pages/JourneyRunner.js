sap.ui.define([
    "sap/fe/test/JourneyRunner",
	"apibusinesspartner/apibusinesspartner/test/integration/pages/BusinessPartnerList",
	"apibusinesspartner/apibusinesspartner/test/integration/pages/BusinessPartnerObjectPage"
], function (JourneyRunner, BusinessPartnerList, BusinessPartnerObjectPage) {
    'use strict';

    var runner = new JourneyRunner({
        launchUrl: sap.ui.require.toUrl('apibusinesspartner/apibusinesspartner') + '/test/flpSandbox.html#apibusinesspartnerapibusinessp-tile',
        pages: {
			onTheBusinessPartnerList: BusinessPartnerList,
			onTheBusinessPartnerObjectPage: BusinessPartnerObjectPage
        },
        async: true
    });

    return runner;
});

