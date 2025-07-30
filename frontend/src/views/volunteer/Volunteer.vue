<template>
  <div class="container mx-auto p-4">
    <h1 class="text-2xl font-bold text-center mb-4">Fiche de présence</h1>
    <div class="flex justify-between items-center mb-4">
      <button class="bg-blue-500 text-white px-2 py-1 rounded">Pentecôte</button>
      <select class="border p-1 rounded">
        <option>JANUARY 2025</option>
      </select>
    </div>
    <div class="grid grid-cols-7 gap-1">
      <div v-for="day in ['SUN', 'MON', 'TUE', 'WED', 'THU', 'FRI', 'SAT']" :key="day" class="text-center font-semibold">{{ day }}</div>
      <div v-for="n in 31" :key="n" class="border p-2 text-center" :class="{ 'bg-red-500 text-white': [12, 18, 19, 20, 21, 25, 30].includes(n) }">
        {{ n }}
      </div>
    </div>
    <div class="mt-4">
      <span class="text-red-500">Jour férié</span>
      <span class="ml-4 text-purple-500">UNV flottant</span>
      <span class="ml-4 text-gray-500">Plénière</span>
    </div>
    <button class="mt-4 bg-green-500 text-white px-4 py-2 rounded">Exporter</button>
  </div>
</template>

<script>
export default {
  name: 'AttendanceSheet',
  data() {
    return {
      holidays: [12, 18, 19, 20, 21, 25, 30]
    }
  }
}
</script>

<style scoped>
/* Add any additional custom styles if needed */
</style>