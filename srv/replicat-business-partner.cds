using { replicat.businesspartner as bp } from '../db/schema';

service ReplicatBusinessPartner @(requires: 'Admin') {

    entity BusinessPartner as projection on bp.A_BusinessPartner;

}