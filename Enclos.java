class Enclos {
	List<Pingouin> Pingouins = new ArrayList();
	Enclos(List<Pingouin> Pingouin) {
		this.pingouins.addAll(pingouins);
	}
	void addPingouin(Pingouin pingouin) {
		pingouins.add(pingouin);
	}
	List<Pingouin> getMale() {
		List<Pingouin> males = new ArrayList();
		for(Pingouin pingouin : pingouins) {
			if (pingouin.getSexe == Sexe.MALE) {
				males.add(pingouin);
			}
		}
		return males;
	}
	int countPingouins() {
		return pingouins.size();
	}
}
